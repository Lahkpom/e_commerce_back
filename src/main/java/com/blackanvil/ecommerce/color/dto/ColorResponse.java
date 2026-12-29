package com.blackanvil.ecommerce.color.dto;

import com.blackanvil.ecommerce.common.model.RowStatus;
import java.time.Instant;

public record ColorResponse(
        Long        id,
        String      name,
        String      desc,
        String      code,
        RowStatus   rowStatus,
        Instant     createdAt,
        Instant     updatedAt
) {}