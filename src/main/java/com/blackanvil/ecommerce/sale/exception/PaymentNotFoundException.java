package com.blackanvil.ecommerce.sale.exception;

import com.blackanvil.ecommerce.common.exception.ResourceNotFoundException;

/**
 * Cuando Mercado Pago notifica un ID de pago inexistente o inalcanzable.
 */
public class PaymentNotFoundException extends ResourceNotFoundException {
    public PaymentNotFoundException(String params) {
        super("pago", params);
    }
}
