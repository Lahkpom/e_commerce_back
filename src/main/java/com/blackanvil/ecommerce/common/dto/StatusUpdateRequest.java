package com.blackanvil.ecommerce.common.dto;

import com.blackanvil.ecommerce.common.model.RowStatus;
import jakarta.validation.constraints.NotNull;

public record StatusUpdateRequest(
        @NotNull(message = "El estado del registro es obligatorio")
        RowStatus rowStatus
) {}