package com.school.digitisation.dto;

import com.school.digitisation.model.AdministrativeRequestStatus;
import com.school.digitisation.model.AdministrativeRequestType;
import java.time.OffsetDateTime;

public record AdministrativeRequestResponse(
    String id,
    AdministrativeRequestType type,
    AdministrativeRequestStatus status,
    OffsetDateTime submittedAt,
    OffsetDateTime lastUpdatedAt,
    String comment,
    StudentDto student
) {}
