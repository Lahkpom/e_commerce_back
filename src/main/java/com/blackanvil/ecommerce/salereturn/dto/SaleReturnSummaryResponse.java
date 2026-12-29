package com.blackanvil.ecommerce.salereturn.dto;

import com.blackanvil.ecommerce.salereturn.model.ReturnReason;
import com.blackanvil.ecommerce.salereturn.model.ReturnResolution;
import com.blackanvil.ecommerce.salereturn.model.ReturnStatus;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Builder
public record SaleReturnSummaryResponse(
        UUID                returnId,
        UUID                saleId,
        UUID                trackingToken,
        String              customerName,
        String              customerEmail,
        ReturnReason        returnReason,
        ReturnResolution    returnResolution,
        ReturnStatus        returnStatus,
        BigDecimal          refundAmount,
        Instant             createdAt,
        Instant             closedAt
) {}