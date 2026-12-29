package com.blackanvil.ecommerce.salereturn.dto;

import com.blackanvil.ecommerce.variant.model.NumericSize;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;

@Builder
public record SaleReturnItemResponse(
        Long        returnItemId,
        Long        saleItemId,
        Long        variantId,
        String      productName,
        String      variantDesc,
        String      variantSku,
        NumericSize variantSize,
        String      colorName,
        String      imageUrl,
        BigDecimal  unitPrice,
        Integer     quantity,
        BigDecimal  subtotal,
        Boolean     restockApproved,
        String      rejectionReason,
        Instant     createdAt
) {}