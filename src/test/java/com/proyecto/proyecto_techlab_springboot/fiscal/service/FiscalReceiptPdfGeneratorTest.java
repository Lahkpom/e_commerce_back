package com.proyecto.proyecto_techlab_springboot.fiscal.service;

import com.proyecto.proyecto_techlab_springboot.fiscal.model.FiscalReceipt;
import com.proyecto.proyecto_techlab_springboot.fiscal.model.FiscalReceiptType;
import com.proyecto.proyecto_techlab_springboot.sale.model.Sale;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FiscalReceiptPdfGeneratorTest {

    private final FiscalReceiptPdfGenerator generator = new FiscalReceiptPdfGenerator();

    @Test
    void generatesPdfWithMockFiscalReceiptDetails() {
        FiscalReceipt receipt = FiscalReceipt.builder()
                .sale(Sale.builder().saleId(UUID.randomUUID()).build())
                .receiptType(FiscalReceiptType.FACTURA_C)
                .pointOfSale(1)
                .receiptNumber(12L)
                .issueDate(LocalDate.of(2026, 12, 22))
                .docType(99)
                .docNumber("0")
                .customerName("Demo Customer")
                .totalAmount(new BigDecimal("1250.50"))
                .cae("12345678901234")
                .build();

        String pdf = new String(this.generator.generate(receipt), StandardCharsets.US_ASCII);

        assertTrue(pdf.startsWith("%PDF-1.4"));
        assertTrue(pdf.contains("DOCUMENTO FISCAL SIMULADO"));
        assertTrue(pdf.contains("Demo Customer"));
        assertTrue(pdf.contains("1250.50"));
        assertTrue(pdf.endsWith("%%EOF\n"));
    }
}
