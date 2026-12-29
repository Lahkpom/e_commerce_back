package com.blackanvil.ecommerce.color.exception;

import com.blackanvil.ecommerce.common.exception.ResourceAlreadyExistsException;

public class ColorAlreadyExistsException extends ResourceAlreadyExistsException {
    public ColorAlreadyExistsException(String params) {
        super("color", params);
    }
}
