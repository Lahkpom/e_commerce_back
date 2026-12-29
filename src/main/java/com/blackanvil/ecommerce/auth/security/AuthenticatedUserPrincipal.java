package com.blackanvil.ecommerce.auth.security;

import com.blackanvil.ecommerce.user.model.UserRole;

import java.util.UUID;

public record AuthenticatedUserPrincipal(UUID userId, String email, UserRole role) {}
