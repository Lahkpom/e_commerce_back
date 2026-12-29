package com.blackanvil.ecommerce.color.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class ColorNotFoundException extends ResourceNotFoundException {
    public ColorNotFoundException(String params) {
        super("color", params);
    }
}
