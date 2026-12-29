package com.blackanvil.ecommerce.fiscal.controller;

import com.blackanvil.ecommerce.fiscal.dto.FiscalReceiptResponse;
import com.blackanvil.ecommerce.fiscal.service.FiscalReceiptAdminService;
import com.blackanvil.ecommerce.auth.security.AuthenticatedUserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/admin/fiscal")
@RequiredArgsConstructor
@PreAuthorize("hasAnyAuthority('OPERATOR', 'ADMIN')")
public class FiscalReceiptAdminController {

    private final FiscalReceiptAdminService fiscalReceiptAdminService;

    @GetMapping("/sales/{saleId}")
    public ResponseEntity<List<FiscalReceiptResponse>> getReceiptsBySale(@PathVariable UUID saleId) {
        return ResponseEntity.ok(this.fiscalReceiptAdminService.getReceiptsBySale(saleId));
    }

    @GetMapping("/{fiscalReceiptId}")
    public ResponseEntity<FiscalReceiptResponse> getReceiptDetail(@PathVariable UUID fiscalReceiptId) {
        return ResponseEntity.ok(this.fiscalReceiptAdminService.getReceiptDetail(fiscalReceiptId));
    }

    @PostMapping("/sales/{saleId}/retry-invoice")
    public ResponseEntity<FiscalReceiptResponse> retryRejectedInvoiceForSale(
            @PathVariable UUID saleId,
            @AuthenticationPrincipal AuthenticatedUserPrincipal principal
    ) {
        return ResponseEntity.ok(this.fiscalReceiptAdminService.retryRejectedInvoiceForSale(saleId, principal.userId()));
    }
}