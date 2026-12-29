package com.blackanvil.ecommerce.image.repository;

import java.util.UUID;

public interface ImagePrimaryProjection {
    UUID getProductId();
    Long getColorId();
    String getImageUrl();
}
