package com.blackanvil.ecommerce.image.mapper;

import com.blackanvil.ecommerce.image.dto.ImageResponse;
import com.blackanvil.ecommerce.image.model.Image;
import org.springframework.stereotype.Component;

@Component
public class ImageMapper {

    public ImageResponse toResponse(Image image) {
        return new ImageResponse(
                image.getImageId(),
                image.getProduct().getProductId(),
                image.getColor().getColorId(),
                image.getImageUrl(),
                image.isPrimary(),
                image.getCreatedAt(),
                image.getUpdatedAt()
        );
    }
}
