package com.blackanvil.ecommerce.image.dto;

import java.time.Instant;
import java.util.UUID;

public record ImageResponse(
        Long    imageId,
        UUID    productId,
        Long    colorId,
        String  imageUrl,
        boolean isPrimary,
        Instant createdAt,
        Instant updatedAt
) {}