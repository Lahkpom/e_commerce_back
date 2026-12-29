package com.blackanvil.ecommerce.variant.dto;

import com.blackanvil.ecommerce.variant.model.NumericSize;
import com.blackanvil.ecommerce.common.model.RowStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record VariantResponse(
        Long            id,
        UUID            productId,
        String          productName,
        Long            colorId,
        String          colorName,
        String          colorCode,
        NumericSize     size,
        String          desc,
        String          sku,
        BigDecimal      price,
        Integer         stock,
        RowStatus       rowStatus,
        Instant         createdAt,
        Instant         updatedAt
) {}