package com.blackanvil.ecommerce.shipping.dto;

import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.shipping.model.ShippingMethod;

import java.math.BigDecimal;
import java.util.List;

public record ShippingZoneResponse(
        Long shippingZoneId,
        ShippingMethod shippingMethod,
        String zoneName,
        String description,
        List<String> postalCodes,
        BigDecimal baseCost,
        String estimatedDays,
        RowStatus rowStatus
) {}
