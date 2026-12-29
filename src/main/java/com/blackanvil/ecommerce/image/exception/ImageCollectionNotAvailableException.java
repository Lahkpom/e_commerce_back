package com.blackanvil.ecommerce.image.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNoLongerAvailableException;

public class ImageCollectionNotAvailableException extends ResourceNoLongerAvailableException {
    public ImageCollectionNotAvailableException(String params) {
        super("galería de imágenes", params);
    }
}
