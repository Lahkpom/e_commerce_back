package com.blackanvil.ecommerce.variant.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNoLongerAvailableException;

public class VariantNoLongerAvailableException extends ResourceNoLongerAvailableException {
    public VariantNoLongerAvailableException(String params) {
        super("variante", params);
    }
}
