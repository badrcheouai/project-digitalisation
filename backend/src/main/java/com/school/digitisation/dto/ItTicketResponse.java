package com.school.digitisation.dto;

import com.school.digitisation.model.TicketPriority;
import com.school.digitisation.model.TicketStatus;
import java.time.OffsetDateTime;

public record ItTicketResponse(
    String id,
    String subject,
    String description,
    TicketPriority priority,
    TicketStatus status,
    OffsetDateTime createdAt,
    OffsetDateTime resolvedAt,
    StudentDto requester
) {}
