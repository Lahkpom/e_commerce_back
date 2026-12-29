package com.blackanvil.ecommerce.sale.exception;

public class InvalidSaleAmountException extends RuntimeException {
    public InvalidSaleAmountException(String message) {
        super(message);
    }
}