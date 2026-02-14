package com.idm.insurancepolicyservicev1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PolicyRequest(
        @NotBlank(message = "Customer document is required")
        String customerDocument,

        @NotBlank(message = "Policy type is required")
        String type,

        @NotNull(message = "Coverage amount is required")
        @Positive(message = "Coverage must be positive")
        BigDecimal coverageAmount,

        @NotNull(message = "Premium is required")
        @Positive(message = "Premium must be positive")
        BigDecimal premium,

        @NotNull(message = "Start date required")
        LocalDate startDate,

        @NotNull(message = "End date required")
        LocalDate endDate
) {
}