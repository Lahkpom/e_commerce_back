package com.blackanvil.ecommerce.fiscal.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class FiscalReceiptNotFoundException extends ResourceNotFoundException {
    public FiscalReceiptNotFoundException(String params) {
        super("documento fiscal", params);
    }
}
