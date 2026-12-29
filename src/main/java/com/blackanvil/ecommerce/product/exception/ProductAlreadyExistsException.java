package com.blackanvil.ecommerce.product.exception;

import com.blackanvil.ecommerce.common.exception.ResourceAlreadyExistsException;

public class ProductAlreadyExistsException extends ResourceAlreadyExistsException {
    public ProductAlreadyExistsException(String params) {
        super("producto", params);
    }
}
