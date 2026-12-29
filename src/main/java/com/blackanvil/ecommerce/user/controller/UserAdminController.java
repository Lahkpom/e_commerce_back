package com.blackanvil.ecommerce.user.controller;

import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.user.dto.AdminUserUpdateRequest;
import com.blackanvil.ecommerce.user.dto.UserAdminSegment;
import com.blackanvil.ecommerce.user.dto.UserResponse;
import com.blackanvil.ecommerce.user.model.UserRole;
import com.blackanvil.ecommerce.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
public class UserAdminController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<Page<UserResponse>> searchUsers(
            @AuthenticationPrincipal AuthenticatedUserPrincipal actor,
            @RequestParam(defaultValue = "CLIENTS") UserAdminSegment segment,
            @RequestParam(required = false) UserRole roleFilter,
            @RequestParam(required = false) RowStatus rowStatus,
            @RequestParam(required = false) String search,
            @PageableDefault(size = 20) Pageable pageable
    ) {
        return ResponseEntity.ok(userService.searchUsersAdmin(
                actor,
                segment,
                roleFilter,
                rowStatus,
                search,
                pageable
        ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable UUID id,
            @Valid @RequestBody AdminUserUpdateRequest request,
            @AuthenticationPrincipal AuthenticatedUserPrincipal actor
    ) {
        return ResponseEntity.ok(userService.updateAdminUser(id, request, actor));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<UserResponse> updateUserStatus(
            @PathVariable UUID id,
            @Valid @RequestBody StatusUpdateRequest request,
            @AuthenticationPrincipal AuthenticatedUserPrincipal actor
    ) {
        return ResponseEntity.ok(userService.updateAdminUserStatus(id, request, actor));
    }
}
