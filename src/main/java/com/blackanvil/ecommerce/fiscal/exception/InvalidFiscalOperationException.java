package com.blackanvil.ecommerce.fiscal.exception;

/**
 * Precondiciones de negocio incumplidas
 */
public class InvalidFiscalOperationException extends RuntimeException {
    public InvalidFiscalOperationException(String message) {
        super(message);
    }
}