package com.blackanvil.ecommerce.image.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class ImageNotFoundException extends ResourceNotFoundException {
    public ImageNotFoundException(String params) {
        super("imagen", params);
    }
}
