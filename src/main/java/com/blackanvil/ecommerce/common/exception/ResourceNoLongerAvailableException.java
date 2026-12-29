package com.blackanvil.ecommerce.common.exception;

import static com.blackanvil.ecommerce.common.util.AuxiliarFunction.capitalize;

public abstract class ResourceNoLongerAvailableException extends RuntimeException {
    protected ResourceNoLongerAvailableException(String obj, String params) {
        super("%s ya no se encuentra disponible: %s".formatted(capitalize(obj), params));
    }
}