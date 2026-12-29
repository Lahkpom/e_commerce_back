package com.blackanvil.ecommerce.common.exception;

import static com.blackanvil.ecommerce.common.util.AuxiliarFunction.capitalize;

public abstract class ResourceAlreadyExistsException extends RuntimeException {
    protected ResourceAlreadyExistsException(String obj, String params) {
        super("Ya existe un/a %s con las credenciales: %s".formatted(capitalize(obj), params));
    }
}