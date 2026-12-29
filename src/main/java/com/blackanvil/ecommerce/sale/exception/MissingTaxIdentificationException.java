package com.blackanvil.ecommerce.sale.exception;

public class MissingTaxIdentificationException extends RuntimeException {
    public MissingTaxIdentificationException(String message) {
        super(message);
    }
}