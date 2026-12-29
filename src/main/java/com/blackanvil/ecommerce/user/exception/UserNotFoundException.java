package com.blackanvil.ecommerce.user.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class UserNotFoundException extends ResourceNotFoundException {
    public UserNotFoundException(String params) {
        super("usuario", params);
    }
}
