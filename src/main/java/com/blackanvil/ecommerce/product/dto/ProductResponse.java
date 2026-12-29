package com.blackanvil.ecommerce.product.dto;

import com.blackanvil.ecommerce.product.model.Category;
import com.blackanvil.ecommerce.product.model.TargetGender;
import com.blackanvil.ecommerce.common.model.RowStatus;

import java.time.Instant;
import java.util.UUID;

public record ProductResponse(
        UUID        id,
        Category    category,
        TargetGender targetGender,
        String      name,
        String      shortDesc,
        String      longDesc,
        RowStatus   status,
        Instant     createdAt,
        Instant     updatedAt
) {}