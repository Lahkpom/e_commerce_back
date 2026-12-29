package com.blackanvil.ecommerce.cart.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class CartItemNotFoundException extends ResourceNotFoundException {
    public CartItemNotFoundException(String params) {
        super("item", "No se encuentra en el carrito el item solicitado asociado al usuario indicado. %s".formatted(params));
    }
}
