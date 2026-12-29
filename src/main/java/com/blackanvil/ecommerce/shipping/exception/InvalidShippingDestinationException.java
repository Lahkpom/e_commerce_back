package com.blackanvil.ecommerce.shipping.exception;

public class InvalidShippingDestinationException extends RuntimeException {
    public InvalidShippingDestinationException(String message) {
        super(message);
    }
}
