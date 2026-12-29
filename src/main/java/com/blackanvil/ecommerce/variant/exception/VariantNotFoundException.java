package com.blackanvil.ecommerce.variant.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class VariantNotFoundException extends ResourceNotFoundException {
    public VariantNotFoundException(String params) {
        super("variante", params);
    }
}
