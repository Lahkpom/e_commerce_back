package com.blackanvil.ecommerce.product.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class ProductNotFoundException extends ResourceNotFoundException {
    public ProductNotFoundException(String params) {
        super("product", params);
    }
}
