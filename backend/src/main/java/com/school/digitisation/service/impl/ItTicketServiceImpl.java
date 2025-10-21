package com.school.digitisation.service.impl;

import com.school.digitisation.dto.CreateItTicketRequest;
import com.school.digitisation.dto.ItTicketResponse;
import com.school.digitisation.dto.StudentDto;
import com.school.digitisation.exception.ResourceNotFoundException;
import com.school.digitisation.model.ItTicket;
import com.school.digitisation.model.Student;
import com.school.digitisation.model.TicketStatus;
import com.school.digitisation.repository.ItTicketRepository;
import com.school.digitisation.repository.StudentRepository;
import com.school.digitisation.service.ItTicketService;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ItTicketServiceImpl implements ItTicketService {

  private final ItTicketRepository itTicketRepository;
  private final StudentRepository studentRepository;

  @Override
  @Transactional
  public ItTicketResponse createTicket(CreateItTicketRequest request) {
    Student requester = studentRepository.findById(request.requesterId())
        .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + request.requesterId()));
    ItTicket ticket = ItTicket.builder()
        .requester(requester)
        .subject(request.subject())
        .description(request.description())
        .priority(request.priority())
        .status(TicketStatus.OPEN)
        .createdAt(OffsetDateTime.now())
        .build();
    ItTicket saved = itTicketRepository.save(ticket);
    return toResponse(saved);
  }

  @Override
  @Transactional
  public ItTicketResponse updateStatus(String ticketId, TicketStatus status) {
    ItTicket ticket = itTicketRepository.findById(ticketId)
        .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id " + ticketId));
    ticket.setStatus(status);
    if (status == TicketStatus.RESOLVED || status == TicketStatus.CLOSED) {
      ticket.setResolvedAt(OffsetDateTime.now());
    }
    ItTicket saved = itTicketRepository.save(ticket);
    return toResponse(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ItTicketResponse> listTickets(TicketStatus status) {
    List<ItTicket> tickets = status == null
        ? itTicketRepository.findAll()
        : itTicketRepository.findAllByStatus(status);
    return tickets.stream().map(this::toResponse).collect(Collectors.toList());
  }

  private ItTicketResponse toResponse(ItTicket ticket) {
    Student requester = ticket.getRequester();
    StudentDto requesterDto = new StudentDto(
        requester.getId(),
        requester.getRegistrationNumber(),
        requester.getFirstName(),
        requester.getLastName(),
        requester.getEmail(),
        requester.getProgram()
    );
    return new ItTicketResponse(
        ticket.getId(),
        ticket.getSubject(),
        ticket.getDescription(),
        ticket.getPriority(),
        ticket.getStatus(),
        ticket.getCreatedAt(),
        ticket.getResolvedAt(),
        requesterDto
    );
  }
}
