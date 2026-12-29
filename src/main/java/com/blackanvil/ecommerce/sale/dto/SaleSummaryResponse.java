package com.blackanvil.ecommerce.sale.dto;

import com.blackanvil.ecommerce.sale.model.PaymentMethod;
import com.blackanvil.ecommerce.sale.model.PaymentStatus;
import com.blackanvil.ecommerce.sale.model.SaleStatus;
import com.blackanvil.ecommerce.shipping.model.ShippingMethod;
import com.blackanvil.ecommerce.user.model.TaxIdType;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Vista liviana para listados paginados en paneles administrativos o listados de historial de pedidos.
 */
@Builder
public record SaleSummaryResponse(
        UUID            saleId,
        UUID            userId,
        UUID            trackingToken,
        String          customerName,
        String          customerEmail,
        TaxIdType       customerTaxIdType,
        String          customerTaxIdNumber,
        ShippingMethod  shippingMethod,
        String          shippingProvince,
        String          shippingLocality,
        String          shippingPostalCode,
        Integer         saleQuantity,
        BigDecimal      saleTotal,
        SaleStatus saleStatus,
        PaymentMethod paymentMethod,
        PaymentStatus paymentStatus,
        boolean         fiscalRejection,
        Instant         saleDeliveredAt,
        Instant         createdAt
) {}