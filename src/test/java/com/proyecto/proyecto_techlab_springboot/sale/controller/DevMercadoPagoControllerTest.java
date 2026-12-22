package com.proyecto.proyecto_techlab_springboot.sale.controller;

import com.proyecto.proyecto_techlab_springboot.sale.client.MockMercadoPagoClient;
import com.proyecto.proyecto_techlab_springboot.sale.dto.DevMercadoPagoSimulateRequest;
import com.proyecto.proyecto_techlab_springboot.sale.model.PaymentMethod;
import com.proyecto.proyecto_techlab_springboot.sale.model.PaymentStatus;
import com.proyecto.proyecto_techlab_springboot.sale.model.Sale;
import com.proyecto.proyecto_techlab_springboot.sale.model.SaleStatus;
import com.proyecto.proyecto_techlab_springboot.sale.service.MercadoPagoWebhookService;
import com.proyecto.proyecto_techlab_springboot.sale.service.SaleService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DevMercadoPagoControllerTest {

    @Mock
    private SaleService saleService;

    @Mock
    private MockMercadoPagoClient mockMercadoPagoClient;

    @Mock
    private MercadoPagoWebhookService webhookService;

    @InjectMocks
    private DevMercadoPagoController controller;

    @Test
    void simulatesPaymentForPendingMercadoPagoSale() {
        UUID saleId = UUID.randomUUID();
        Sale sale = sale(saleId, SaleStatus.PENDIENTE, PaymentStatus.PENDIENTE);
        when(this.saleService.getSaleByIdOrElseThrow(saleId)).thenReturn(sale, sale);
        when(this.mockMercadoPagoClient.registerSimulatedPayment(
                saleId,
                "pending",
                sale.getSaleTotal()
        )).thenReturn(123L);
        when(this.mockMercadoPagoClient.createWebhookSignature(eq("123"), anyString()))
                .thenReturn("mock-signature");

        var response = this.controller.simulatePayment(
                new DevMercadoPagoSimulateRequest(saleId, "pending")
        );

        assertEquals(saleId, response.saleId());
        verify(this.webhookService).processNotification(
                "mock-signature",
                "payment.updated",
                "payment",
                "123"
        );
    }

    @Test
    void rejectsPaymentSimulationWhenPaymentIsNoLongerPending() {
        UUID saleId = UUID.randomUUID();
        when(this.saleService.getSaleByIdOrElseThrow(saleId))
                .thenReturn(sale(saleId, SaleStatus.PENDIENTE, PaymentStatus.RECHAZADO));

        assertThrows(
                ResponseStatusException.class,
                () -> this.controller.simulatePayment(
                        new DevMercadoPagoSimulateRequest(saleId, "approved")
                )
        );

        verifyNoInteractions(this.mockMercadoPagoClient, this.webhookService);
    }

    private Sale sale(UUID saleId, SaleStatus saleStatus, PaymentStatus paymentStatus) {
        return Sale.builder()
                .saleId(saleId)
                .saleStatus(saleStatus)
                .paymentStatus(paymentStatus)
                .paymentMethod(PaymentMethod.MERCADO_PAGO)
                .saleTotal(new BigDecimal("1250.50"))
                .build();
    }
}
