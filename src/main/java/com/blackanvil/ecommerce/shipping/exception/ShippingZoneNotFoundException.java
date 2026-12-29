package com.blackanvil.ecommerce.shipping.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

public class ShippingZoneNotFoundException extends ResourceNotFoundException {
    public ShippingZoneNotFoundException(String params) {
        super("zona de envío", params);
    }
}
