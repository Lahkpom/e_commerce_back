package com.blackanvil.ecommerce.color.mapper;

import com.blackanvil.ecommerce.color.dto.ColorResponse;
import com.blackanvil.ecommerce.color.model.Color;
import org.springframework.stereotype.Component;

@Component
public class ColorMapper {

    public ColorResponse toResponse(Color color) {
        return new ColorResponse(
                color.getColorId(),
                color.getColorName(),
                color.getColorDesc(),
                color.getColorCode(),
                color.getRowStatus(),
                color.getCreatedAt(),
                color.getUpdatedAt()
        );
    }
}
