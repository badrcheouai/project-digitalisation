package com.school.digitisation.controller;

import com.school.digitisation.dto.CreateItTicketRequest;
import com.school.digitisation.dto.ItTicketResponse;
import com.school.digitisation.model.TicketStatus;
import com.school.digitisation.service.ItTicketService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/it-tickets")
@RequiredArgsConstructor
public class ItTicketController {

  private final ItTicketService itTicketService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ItTicketResponse createTicket(@Valid @RequestBody CreateItTicketRequest request) {
    return itTicketService.createTicket(request);
  }

  @PutMapping("/{id}/status")
  public ItTicketResponse updateStatus(
      @PathVariable String id,
      @RequestParam TicketStatus status) {
    return itTicketService.updateStatus(id, status);
  }

  @GetMapping
  public List<ItTicketResponse> list(@RequestParam(required = false) TicketStatus status) {
    return itTicketService.listTickets(status);
  }
}
