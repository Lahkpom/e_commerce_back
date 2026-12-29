package com.blackanvil.ecommerce.sale.dto;

import com.blackanvil.ecommerce.sale.model.PaymentStatus;
import com.blackanvil.ecommerce.sale.model.SaleStatus;

import java.util.UUID;

public record DevMercadoPagoSimulateResponse(
        UUID saleId,
        String redirectUrl,
        SaleStatus saleStatus,
        PaymentStatus paymentStatus
) {}
