package com.blackanvil.ecommerce.shipping.dto;

import com.blackanvil.ecommerce.shipping.model.ShippingMethod;

import java.math.BigDecimal;

public record ShippingQuoteResponse(
        ShippingMethod shippingMethod,
        String zoneName,
        String description,
        BigDecimal shippingCost,
        String estimatedDays,
        boolean cashPaymentAllowed
) {}
