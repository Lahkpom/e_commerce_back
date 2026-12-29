package com.blackanvil.ecommerce.sale.exception;

import com.blackanvil.ecommerce.common.exception.InvalidStatusTransitionException;

public class InvalidSaleStatusTransitionException extends InvalidStatusTransitionException {
    public InvalidSaleStatusTransitionException(String message) {
        super(message);
    }

    public InvalidSaleStatusTransitionException(String currentStatus, String targetStatus) {
        super("venta", currentStatus, targetStatus);
    }
}