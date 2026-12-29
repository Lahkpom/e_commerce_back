package com.blackanvil.ecommerce.variant.controller;

import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.variant.dto.PublicProductVariantResponse;
import com.blackanvil.ecommerce.variant.dto.VariantCreateRequest;
import com.blackanvil.ecommerce.variant.dto.VariantResponse;
import com.blackanvil.ecommerce.variant.dto.VariantUpdateRequest;
import com.blackanvil.ecommerce.variant.model.NumericSize;
import com.blackanvil.ecommerce.variant.service.VariantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/variants")
@RequiredArgsConstructor
public class VariantController {

    private final VariantService variantService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
    public ResponseEntity<Page<VariantResponse>> searchVariantsAdmin(
            @RequestParam(required = false) UUID productId,
            @RequestParam(required = false) Long colorId,
            @RequestParam(required = false) NumericSize size,
            @RequestParam(required = false) RowStatus rowStatus,
            @RequestParam(required = false) String search,
            @PageableDefault(size = 20) Pageable pageable
    ) {
        return ResponseEntity.ok(variantService.searchVariantsAdmin(
                productId,
                colorId,
                size,
                rowStatus,
                search,
                pageable
        ));
    }

    @GetMapping("/by-product/{productId}")
    public ResponseEntity<List<VariantResponse>> getVariantsByProduct(
            @PathVariable                           UUID    productId,
            @RequestParam(defaultValue = "false")   boolean includeInactive
    ) {
        return ResponseEntity.ok(variantService.getVariantsByProduct(productId, includeInactive));
    }

    @GetMapping("/public/by-product/{productId}")
    public ResponseEntity<List<PublicProductVariantResponse>> getPublicVariantsByProduct(
            @PathVariable UUID productId
    ) {
        return ResponseEntity.ok(variantService.getPublicVariantsByProduct(productId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VariantResponse> getVariantById(@PathVariable Long id) {
        return ResponseEntity.ok(variantService.getVariantById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
    public ResponseEntity<VariantResponse> createVariant(@Valid @RequestBody VariantCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(variantService.createVariant(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
    public ResponseEntity<VariantResponse> updateVariant(
            @PathVariable       Long                    id,
            @Valid @RequestBody VariantUpdateRequest    request
    ) {
        return ResponseEntity.ok(variantService.updateVariant(id, request));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
    public ResponseEntity<VariantResponse> updateVariantStatus(
            @PathVariable       Long                id,
            @Valid @RequestBody StatusUpdateRequest request,
            @AuthenticationPrincipal AuthenticatedUserPrincipal actor
    ) {
        return ResponseEntity.ok(variantService.updateVariantStatus(id, request, actor));
    }
}