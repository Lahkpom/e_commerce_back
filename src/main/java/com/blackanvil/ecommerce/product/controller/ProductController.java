package com.blackanvil.ecommerce.product.controller;

import com.blackanvil.ecommerce.product.dto.ProductCatalogResponse;
import com.blackanvil.ecommerce.product.dto.ProductResponse;
import com.blackanvil.ecommerce.product.model.TargetGender;
import com.blackanvil.ecommerce.product.service.ProductService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<Page<ProductCatalogResponse>> getProducts(
            @RequestParam(name = "targetGender") TargetGender targetGender,
            @PageableDefault(size = 20) Pageable pageable
        ) {
        Page<ProductCatalogResponse> res = this.productService.getAllPublicProducts(targetGender, pageable);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable UUID id) {
        ProductResponse res = this.productService.getPublicProductById(id);
        return ResponseEntity.ok(res);
    }
}