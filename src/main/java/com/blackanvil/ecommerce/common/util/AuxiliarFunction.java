package com.blackanvil.ecommerce.common.util;

import static com.blackanvil.ecommerce.common.util.ValidationUtil.isBlank;

public final class AuxiliarFunction {
    private AuxiliarFunction() {}

    public static String capitalize(String str) {
        if (isBlank(str)) return str;

        String trimmed = str.trim();
        return "%s%s".formatted(
                trimmed.substring(0, 1).toUpperCase(),
                trimmed.substring(1).toLowerCase()
        );
    }
}