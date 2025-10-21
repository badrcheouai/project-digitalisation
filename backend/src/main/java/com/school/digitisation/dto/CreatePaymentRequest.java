package com.school.digitisation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record CreatePaymentRequest(
    @NotBlank String studentId,
    @NotNull BigDecimal amount,
    @NotBlank String currency
) {}
