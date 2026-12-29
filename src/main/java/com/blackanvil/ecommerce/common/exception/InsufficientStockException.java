package com.blackanvil.ecommerce.common.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String params) {
        super("Stock insuficiente. %s".formatted(params));
    }
}
