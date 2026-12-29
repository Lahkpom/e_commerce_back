package com.blackanvil.ecommerce.salereturn.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class SaleReturnNotFoundException extends ResourceNotFoundException {
    public SaleReturnNotFoundException(String params) {
        super("devolución", params);
    }
}
