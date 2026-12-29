package com.blackanvil.ecommerce.auth.exception;

public class AccountLockedException extends RuntimeException {
    public AccountLockedException(String time) {
        super("La cuenta está temporalmente suspendida por reiterados intentos fallidos hasta %s".formatted(time));
    }
}