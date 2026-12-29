package com.blackanvil.ecommerce.user.controller;

import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.user.service.UserService;
import com.blackanvil.ecommerce.user.dto.PasswordUpdateRequest;
import com.blackanvil.ecommerce.user.dto.UserResponse;
import com.blackanvil.ecommerce.user.dto.UserUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PreAuthorize("#id == authentication.principal.userId() or hasAnyAuthority('OPERATOR', 'ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        return ResponseEntity.ok(this.userService.getUserById(id));
    }

    @PreAuthorize("#id == authentication.principal.userId() or hasAnyAuthority('OPERATOR', 'ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable       UUID                id,
            @Valid @RequestBody UserUpdateRequest request
    ) {
        return ResponseEntity.ok(this.userService.updateUser(id, request));
    }

    @PreAuthorize("#id == authentication.principal.userId() or hasAnyAuthority('OPERATOR', 'ADMIN')")
    @PatchMapping("/{id}/password")
    public ResponseEntity<UserResponse> updateUserPassword(
            @PathVariable       UUID                    id,
            @Valid @RequestBody PasswordUpdateRequest request
    ) {
        return ResponseEntity.ok(this.userService.updateUserPassword(id, request));
    }

    @PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<UserResponse> updateUserStatus(
            @PathVariable       UUID                id,
            @Valid @RequestBody StatusUpdateRequest request,
            @AuthenticationPrincipal AuthenticatedUserPrincipal actor
    ) {
        return ResponseEntity.ok(this.userService.updateUserStatus(id, request, actor));
    }
}
