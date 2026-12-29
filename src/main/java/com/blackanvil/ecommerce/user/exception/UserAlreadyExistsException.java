package com.blackanvil.ecommerce.user.exception;

import com.blackanvil.ecommerce.common.exception.ResourceAlreadyExistsException;

public class UserAlreadyExistsException extends ResourceAlreadyExistsException {
    public UserAlreadyExistsException(String params) {
        super("usuario", params);
    }
}
