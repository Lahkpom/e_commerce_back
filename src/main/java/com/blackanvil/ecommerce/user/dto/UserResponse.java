package com.blackanvil.ecommerce.user.dto;

import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.user.model.TaxIdType;
import com.blackanvil.ecommerce.user.model.UserRole;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID        userId,
        UserRole    userRole,
        String      userName,
        String      userEmail,
        String      userPhone,
        String      companyName,
        TaxIdType   taxIdType,
        String      taxIdNumber,
        Instant     lastLoginAt,
        Instant     passwordExpiresAt,
        RowStatus   rowStatus
) {}
