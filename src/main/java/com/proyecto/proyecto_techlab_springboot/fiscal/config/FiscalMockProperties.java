package com.proyecto.proyecto_techlab_springboot.fiscal.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;

@Validated
@ConfigurationProperties(prefix = "fiscal.mock")
public record FiscalMockProperties(
        @NotBlank String cuit,
        @NotNull @Positive Integer pointOfSale,
        @NotNull @Positive BigDecimal anonymousInvoiceLimit
) {}
