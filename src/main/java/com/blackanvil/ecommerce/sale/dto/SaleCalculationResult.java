package com.blackanvil.ecommerce.sale.dto;

import java.math.BigDecimal;

public record SaleCalculationResult(
        int         totalQuantity,
        BigDecimal  subtotal,
        BigDecimal  discountPercentage,
        BigDecimal  discountAmount,
        BigDecimal  shippingCost,
        BigDecimal  total
) {}