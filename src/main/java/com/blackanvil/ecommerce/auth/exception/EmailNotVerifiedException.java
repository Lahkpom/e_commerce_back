package com.blackanvil.ecommerce.auth.exception;

public class EmailNotVerifiedException extends RuntimeException {
    public EmailNotVerifiedException() {
        super("El Email aún no ha sido verificado.");
    }
}