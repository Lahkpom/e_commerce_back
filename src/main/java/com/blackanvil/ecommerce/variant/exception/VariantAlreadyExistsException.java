package com.blackanvil.ecommerce.variant.exception;

import com.blackanvil.ecommerce.common.exception.ResourceAlreadyExistsException;

public class VariantAlreadyExistsException extends ResourceAlreadyExistsException {
    public VariantAlreadyExistsException(String params) {
        super("variante", params);
    }
}
