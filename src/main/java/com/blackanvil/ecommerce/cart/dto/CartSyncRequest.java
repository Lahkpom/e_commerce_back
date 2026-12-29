package com.blackanvil.ecommerce.cart.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CartSyncRequest(
        @NotNull List<@Valid CartItemRequest> items
) {}
