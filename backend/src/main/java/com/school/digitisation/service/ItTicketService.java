package com.school.digitisation.service;

import com.school.digitisation.dto.CreateItTicketRequest;
import com.school.digitisation.dto.ItTicketResponse;
import com.school.digitisation.model.TicketStatus;
import java.util.List;

public interface ItTicketService {

  ItTicketResponse createTicket(CreateItTicketRequest request);

  ItTicketResponse updateStatus(String ticketId, TicketStatus status);

  List<ItTicketResponse> listTickets(TicketStatus status);
}
