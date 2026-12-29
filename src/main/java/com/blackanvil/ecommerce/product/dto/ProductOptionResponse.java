package com.blackanvil.ecommerce.product.dto;

import com.blackanvil.ecommerce.product.model.TargetGender;
import com.blackanvil.ecommerce.common.model.RowStatus;

import java.util.UUID;

public record ProductOptionResponse(UUID id, String name, TargetGender targetGender, RowStatus rowStatus) {}
