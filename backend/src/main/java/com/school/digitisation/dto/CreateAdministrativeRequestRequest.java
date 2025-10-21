package com.school.digitisation.dto;

import com.school.digitisation.model.AdministrativeRequestType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateAdministrativeRequestRequest(
    @NotBlank String studentId,
    @NotNull AdministrativeRequestType type,
    String comment
) {}
