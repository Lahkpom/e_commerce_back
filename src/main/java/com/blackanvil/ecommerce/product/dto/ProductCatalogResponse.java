package com.blackanvil.ecommerce.product.dto;

import com.blackanvil.ecommerce.product.model.Category;
import com.blackanvil.ecommerce.product.model.TargetGender;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ProductCatalogResponse(
        UUID id,
        Category category,
        TargetGender targetGender,
        String name,
        String shortDesc,
        BigDecimal minPrice,
        Long sizeCount,
        Long colorCount,
        List<ProductCatalogImageResponse> mainImagesUrl
) {}
