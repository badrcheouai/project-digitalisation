package com.school.digitisation.dto;

import com.school.digitisation.model.PaymentStatus;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record PaymentResponse(
    String id,
    BigDecimal amount,
    String currency,
    PaymentStatus status,
    OffsetDateTime createdAt,
    OffsetDateTime confirmedAt,
    String externalReference,
    StudentDto student
) {}
