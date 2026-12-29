package com.blackanvil.ecommerce.model;

import com.blackanvil.ecommerce.user.model.Users;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class UsersBuilderTest {

    @Test
    void defaultsFailedLoginAttemptsToZero() {
        Users user = Users.builder().build();

        assertEquals(0, user.getFailedLoginAttempts());
        assertFalse(user.isMustChangePassword());
    }
}