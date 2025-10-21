package com.school.digitisation.repository;

import com.school.digitisation.model.Payment;
import com.school.digitisation.model.PaymentStatus;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, String> {

  Optional<Payment> findByExternalReference(String externalReference);

  long countByStatus(PaymentStatus status);
}
