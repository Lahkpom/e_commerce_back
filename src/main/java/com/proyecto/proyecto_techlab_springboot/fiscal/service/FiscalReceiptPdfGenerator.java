package com.proyecto.proyecto_techlab_springboot.fiscal.service;

import com.proyecto.proyecto_techlab_springboot.fiscal.model.FiscalReceipt;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class FiscalReceiptPdfGenerator {

    public byte[] generate(FiscalReceipt receipt) {
        List<String> lines = List.of(
                "E-commerce Demo",
                "DOCUMENTO FISCAL SIMULADO - SIN VALIDEZ FISCAL",
                "Tipo: " + receipt.getReceiptType().getDescription(),
                "Comprobante: %05d-%08d".formatted(receipt.getPointOfSale(), receipt.getReceiptNumber()),
                "Fecha: " + receipt.getIssueDate(),
                "Cliente: " + receipt.getCustomerName(),
                "Documento: %d - %s".formatted(receipt.getDocType(), receipt.getDocNumber()),
                "Total: $%s".formatted(receipt.getTotalAmount().toPlainString()),
                "CAE simulado: " + receipt.getCae(),
                "Venta: " + receipt.getSale().getSaleId()
        );

        StringBuilder content = new StringBuilder("BT\n/F1 14 Tf\n");
        for (int index = 0; index < lines.size(); index++) {
            String safeLine = lines.get(index)
                    .replaceAll("[^\\x20-\\x7E]", "?")
                    .replace("\\", "\\\\")
                    .replace("(", "\\(")
                    .replace(")", "\\)");
            int fontSize = index == 0 ? 18 : 11;
            content.append("/F1 ").append(fontSize).append(" Tf\n")
                    .append("1 0 0 1 50 ").append(780 - index * 30).append(" Tm\n")
                    .append('(').append(safeLine).append(") Tj\n");
        }
        content.append("ET\n");
        String contentStream = content.toString();
        int contentLength = contentStream.getBytes(StandardCharsets.US_ASCII).length;

        List<String> objects = List.of(
                "<< /Type /Catalog /Pages 2 0 R >>",
                "<< /Type /Pages /Kids [3 0 R] /Count 1 >>",
                "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] /Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>",
                "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>",
                "<< /Length " + contentLength + " >>\nstream\n" + contentStream + "endstream"
        );

        StringBuilder pdf = new StringBuilder("%PDF-1.4\n");
        List<Integer> offsets = new ArrayList<>();
        for (int index = 0; index < objects.size(); index++) {
            offsets.add(pdf.toString().getBytes(StandardCharsets.US_ASCII).length);
            pdf.append(index + 1).append(" 0 obj\n")
                    .append(objects.get(index)).append("\nendobj\n");
        }

        int crossReferenceOffset = pdf.toString().getBytes(StandardCharsets.US_ASCII).length;
        pdf.append("xref\n0 ").append(objects.size() + 1).append("\n")
                .append("0000000000 65535 f \n");
        for (int offset : offsets)
            pdf.append(String.format(Locale.ROOT, "%010d 00000 n \n", offset));

        pdf.append("trailer\n<< /Size ").append(objects.size() + 1)
                .append(" /Root 1 0 R >>\nstartxref\n")
                .append(crossReferenceOffset).append("\n%%EOF\n");
        return pdf.toString().getBytes(StandardCharsets.US_ASCII);
    }
}
