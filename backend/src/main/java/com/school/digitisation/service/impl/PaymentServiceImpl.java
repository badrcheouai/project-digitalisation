package com.school.digitisation.service.impl;

import com.school.digitisation.dto.CreatePaymentRequest;
import com.school.digitisation.dto.PaymentResponse;
import com.school.digitisation.dto.StudentDto;
import com.school.digitisation.exception.ResourceNotFoundException;
import com.school.digitisation.model.Payment;
import com.school.digitisation.model.PaymentStatus;
import com.school.digitisation.model.Student;
import com.school.digitisation.repository.PaymentRepository;
import com.school.digitisation.repository.StudentRepository;
import com.school.digitisation.service.PaymentService;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

  private final PaymentRepository paymentRepository;
  private final StudentRepository studentRepository;

  @Override
  @Transactional
  public PaymentResponse initiatePayment(CreatePaymentRequest request) {
    Student student = studentRepository.findById(request.studentId())
        .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + request.studentId()));
    String externalRef = "PSP-" + UUID.randomUUID().toString();
    Payment payment = Payment.builder()
        .student(student)
        .amount(request.amount())
        .currency(request.currency())
        .status(PaymentStatus.INITIATED)
        .createdAt(OffsetDateTime.now())
        .externalReference(externalRef)
        .build();
    Payment saved = paymentRepository.save(payment);
    return toResponse(saved);
  }

  @Override
  @Transactional
  public PaymentResponse confirmPayment(String externalReference, boolean success) {
    Payment payment = paymentRepository.findByExternalReference(externalReference)
        .orElseThrow(() -> new ResourceNotFoundException("Payment not found with ref " + externalReference));
    payment.setStatus(success ? PaymentStatus.SUCCEEDED : PaymentStatus.FAILED);
    payment.setConfirmedAt(OffsetDateTime.now());
    Payment saved = paymentRepository.save(payment);
    return toResponse(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<PaymentResponse> listPayments() {
    return paymentRepository.findAll().stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  private PaymentResponse toResponse(Payment payment) {
    Student student = payment.getStudent();
    StudentDto studentDto = new StudentDto(
        student.getId(),
        student.getRegistrationNumber(),
        student.getFirstName(),
        student.getLastName(),
        student.getEmail(),
        student.getProgram()
    );
    return new PaymentResponse(
        payment.getId(),
        payment.getAmount(),
        payment.getCurrency(),
        payment.getStatus(),
        payment.getCreatedAt(),
        payment.getConfirmedAt(),
        payment.getExternalReference(),
        studentDto
    );
  }
}
