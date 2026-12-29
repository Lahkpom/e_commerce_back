package com.blackanvil.ecommerce.shipping.dto;

public record ShippingQuoteRequest(
        boolean isPickup,
        String province,
        String locality,
        String postalCode
) {}
