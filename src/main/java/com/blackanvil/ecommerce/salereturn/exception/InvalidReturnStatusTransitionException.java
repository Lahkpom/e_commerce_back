package com.blackanvil.ecommerce.salereturn.exception;

import com.blackanvil.ecommerce.common.exception.InvalidStatusTransitionException;
import com.blackanvil.ecommerce.salereturn.model.ReturnStatus;

public class InvalidReturnStatusTransitionException extends InvalidStatusTransitionException {

    public InvalidReturnStatusTransitionException(ReturnStatus currentStatus, ReturnStatus targetStatus) {
        super("devolución", currentStatus.toString(), targetStatus.toString());
    }

    public InvalidReturnStatusTransitionException(String message) {
        super(message);
    }
}