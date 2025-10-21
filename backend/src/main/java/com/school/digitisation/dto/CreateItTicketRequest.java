package com.school.digitisation.dto;

import com.school.digitisation.model.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateItTicketRequest(
    @NotBlank String requesterId,
    @NotBlank String subject,
    String description,
    @NotNull TicketPriority priority
) {}
