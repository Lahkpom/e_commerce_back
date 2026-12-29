package com.blackanvil.ecommerce.sale.dto;

import com.blackanvil.ecommerce.sale.model.PaymentMethod;
import com.blackanvil.ecommerce.sale.model.PaymentStatus;
import com.blackanvil.ecommerce.sale.model.SaleStatus;
import com.blackanvil.ecommerce.shipping.model.ShippingMethod;
import com.blackanvil.ecommerce.user.model.TaxIdType;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Respuesta completa de la orden. Se usa tanto en la pantalla de éxito inmediata del front, como 
 * en el endpoint del Magic Link para invitados y en el historial de compras del usuario.
 */
@Builder
public record SaleResponse(
        UUID                    saleId,
        UUID                    userId,
        UUID                    trackingToken,
        String                  customerName,
        String                  customerEmail,
        String                  customerPhone,
        TaxIdType               customerTaxIdType,
        String                  customerTaxIdNumber,
        String                  customerNotes,
        ShippingMethod          shippingMethod,
        String                  shippingProvince,
        String                  shippingLocality,
        String                  shippingPostalCode,
        String                  shippingAddress,
        Integer                 saleQuantity,
        BigDecimal              saleSubtotal,
        BigDecimal              saleDiscountAmount,
        BigDecimal              shippingCost,
        BigDecimal              saleTotal,
        Instant                 saleShippedAt,
        Instant                 saleDeliveredAt,
        SaleStatus saleStatus,
        PaymentMethod paymentMethod,
        PaymentStatus paymentStatus,
        boolean                 fiscalRejection,
        String                  internalNotes,
        String                  mpPreferenceId,
        String                  mpInitPoint, // URL provista por MP para redirección al Checkout Pro
        Instant                 createdAt,
        Instant                 updatedAt,
        List<SaleItemResponse>  items
) {}