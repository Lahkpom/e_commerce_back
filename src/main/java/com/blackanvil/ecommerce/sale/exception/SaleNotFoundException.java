package com.blackanvil.ecommerce.sale.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class SaleNotFoundException extends ResourceNotFoundException {
    public SaleNotFoundException(String params) {
        super("venta", params);
    }
}
