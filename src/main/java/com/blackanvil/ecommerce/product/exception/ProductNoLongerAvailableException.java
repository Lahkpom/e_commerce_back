package com.blackanvil.ecommerce.product.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNoLongerAvailableException;

public class ProductNoLongerAvailableException extends ResourceNoLongerAvailableException {
    public ProductNoLongerAvailableException(String params) {
        super("producto", params);
    }
}
