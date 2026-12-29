package com.blackanvil.ecommerce.product.event;

import java.util.UUID;

public record ProductDeletedEvent(UUID productId) {}
