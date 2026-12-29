package com.blackanvil.ecommerce.product.controller;

import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import com.blackanvil.ecommerce.common.dto.StatusUpdateRequest;
import com.blackanvil.ecommerce.common.model.RowStatus;
import com.blackanvil.ecommerce.product.dto.ProductCreateRequest;
import com.blackanvil.ecommerce.product.dto.ProductOptionResponse;
import com.blackanvil.ecommerce.product.dto.ProductResponse;
import com.blackanvil.ecommerce.product.dto.ProductUpdateRequest;
import com.blackanvil.ecommerce.product.model.TargetGender;
import com.blackanvil.ecommerce.product.service.ProductService;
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
@RequestMapping("/admin/products")
@RequiredArgsConstructor
@PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
public class ProductAdminController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductCreateRequest req) {
        ProductResponse res = this.productService.createProduct(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getProducts(
            @RequestParam(required = false) TargetGender targetGender,
            @RequestParam(required = false) RowStatus rowStatus,
            @RequestParam(required = false) String search,
            @PageableDefault(size = 20) Pageable pageable
    ) {
        Page<ProductResponse> res = this.productService.getAllAdminProducts(
                targetGender,
                rowStatus,
                search,
                pageable
        );
        return ResponseEntity.ok(res);
    }

    @GetMapping("/options")
    public ResponseEntity<List<ProductOptionResponse>> getProductOptions() {
        return ResponseEntity.ok(this.productService.getProductOptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable UUID id) {
        ProductResponse res = this.productService.getAdminProductById(id);
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable       UUID                    id,
            @Valid @RequestBody ProductUpdateRequest    request
    ) {
        ProductResponse response = this.productService.updateProduct(id, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ProductResponse> updateProductStatus(
            @PathVariable       UUID                id,
            @Valid @RequestBody StatusUpdateRequest request,
            @AuthenticationPrincipal AuthenticatedUserPrincipal actor
    ) {
        ProductResponse response = this.productService.updateProductStatus(id, request, actor);
        return ResponseEntity.ok(response);
    }
}