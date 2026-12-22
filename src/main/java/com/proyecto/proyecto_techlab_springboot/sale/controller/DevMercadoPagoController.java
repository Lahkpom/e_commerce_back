package com.proyecto.proyecto_techlab_springboot.sale.controller;

import com.proyecto.proyecto_techlab_springboot.sale.client.MockMercadoPagoClient;
import com.proyecto.proyecto_techlab_springboot.sale.dto.DevMercadoPagoSimulateRequest;
import com.proyecto.proyecto_techlab_springboot.sale.dto.DevMercadoPagoSimulateResponse;
import com.proyecto.proyecto_techlab_springboot.sale.model.PaymentMethod;
import com.proyecto.proyecto_techlab_springboot.sale.model.PaymentStatus;
import com.proyecto.proyecto_techlab_springboot.sale.model.Sale;
import com.proyecto.proyecto_techlab_springboot.sale.model.SaleStatus;
import com.proyecto.proyecto_techlab_springboot.sale.service.MercadoPagoWebhookService;
import com.proyecto.proyecto_techlab_springboot.sale.service.SaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Map;

@RestController
@Profile("dev")
@RequestMapping("/dev/payments/mercadopago")
@RequiredArgsConstructor
public class DevMercadoPagoController {

    private static final String SUCCESS_URL = "http://localhost:5173/checkout/success";
    private static final String PENDING_URL = "http://localhost:5173/checkout/pending";
    private static final String FAILURE_URL = "http://localhost:5173/checkout/failure";

    private final SaleService saleService;
    private final MockMercadoPagoClient mockMercadoPagoClient;
    private final MercadoPagoWebhookService webhookService;

    @PostMapping("/simulate")
    public DevMercadoPagoSimulateResponse simulatePayment(
            @Valid @RequestBody DevMercadoPagoSimulateRequest request
    ) {
        Sale sale = saleService.getSaleByIdOrElseThrow(request.saleId());
        if (sale.getPaymentMethod() != PaymentMethod.MERCADO_PAGO
                || sale.getSaleStatus() != SaleStatus.PENDIENTE
                || sale.getPaymentStatus() != PaymentStatus.PENDIENTE) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Solo se pueden simular pagos de Mercado Pago para ventas pendientes."
            );
        }

        Long paymentId = mockMercadoPagoClient.registerSimulatedPayment(
                sale.getSaleId(),
                request.outcome(),
                sale.getSaleTotal()
        );
        String paymentIdText = paymentId.toString();
        String timestamp = Long.toString(Instant.now().getEpochSecond());
        String signature = mockMercadoPagoClient.createWebhookSignature(paymentIdText, timestamp);

        Map<String, Object> payload = Map.of(
                "action", "payment.updated",
                "type", "payment",
                "data", Map.of("id", paymentIdText)
        );
        Map<?, ?> data = (Map<?, ?>) payload.get("data");
        webhookService.processNotification(
                signature,
                (String) payload.get("action"),
                (String) payload.get("type"),
                String.valueOf(data.get("id"))
        );

        Sale updatedSale = saleService.getSaleByIdOrElseThrow(sale.getSaleId());
        String redirectUrl = switch (request.outcome()) {
            case "approved" -> SUCCESS_URL;
            case "pending" -> PENDING_URL;
            case "rejected" -> FAILURE_URL;
            default -> throw new IllegalStateException("Resultado validado inesperadamente.");
        };
        return new DevMercadoPagoSimulateResponse(
                updatedSale.getSaleId(),
                redirectUrl,
                updatedSale.getSaleStatus(),
                updatedSale.getPaymentStatus()
        );
    }
}
