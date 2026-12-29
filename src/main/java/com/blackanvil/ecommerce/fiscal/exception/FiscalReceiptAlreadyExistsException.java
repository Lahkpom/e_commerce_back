package com.blackanvil.ecommerce.fiscal.exception;

import com.blackanvil.ecommerce.common.exception.ResourceAlreadyExistsException;

public class FiscalReceiptAlreadyExistsException extends ResourceAlreadyExistsException {
    public FiscalReceiptAlreadyExistsException(String params) {
        super("comprobante fiscal", params);
    }
}