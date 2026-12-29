package com.blackanvil.ecommerce.color.controller;

import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.color.dto.ColorCreateRequest;
import com.blackanvil.ecommerce.color.dto.ColorResponse;
import com.blackanvil.ecommerce.color.dto.ColorUpdateRequest;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.color.service.ColorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/colors")
@RequiredArgsConstructor
@PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
public class ColorAdminController {

    private final ColorService colorService;

    @PostMapping
    public ResponseEntity<ColorResponse> createColor(@Valid @RequestBody ColorCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(colorService.createColor(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColorResponse> updateColor(
            @PathVariable       Long                id,
            @Valid @RequestBody ColorUpdateRequest  request
    ) {
        return ResponseEntity.ok(colorService.updateColor(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ColorResponse> updateColorStatus(
            @PathVariable       Long                id,
            @Valid @RequestBody StatusUpdateRequest request,
            @AuthenticationPrincipal AuthenticatedUserPrincipal actor
    ) {
        return ResponseEntity.ok(colorService.updateColorStatus(id, request, actor));
    }
}