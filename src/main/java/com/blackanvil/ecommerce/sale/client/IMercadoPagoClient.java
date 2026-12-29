package com.blackanvil.ecommerce.sale.client;

import com.blackanvil.ecommerce.sale.dto.MercadoPagoPreferenceResult;
import com.blackanvil.ecommerce.sale.model.Sale;

import java.math.BigDecimal;
import java.util.UUID;

public interface IMercadoPagoClient {

    MercadoPagoPreferenceResult createPreference(Sale sale);

    MercadoPagoPaymentDetails getPaymentDetails(Long paymentId);

    void validateWebhookSignature(String xSignatureHeader, String dataId);

    Long refundPayment(Long mpPaymentId, BigDecimal amountToRefund, UUID returnId);

    record MercadoPagoPaymentDetails(
            Long paymentId,
            String status,
            String externalReference,
            BigDecimal transactionAmount
    ) {}
}