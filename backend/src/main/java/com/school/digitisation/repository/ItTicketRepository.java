package com.school.digitisation.repository;

import com.school.digitisation.model.ItTicket;
import com.school.digitisation.model.TicketStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItTicketRepository extends JpaRepository<ItTicket, String> {

  List<ItTicket> findAllByStatus(TicketStatus status);
}
