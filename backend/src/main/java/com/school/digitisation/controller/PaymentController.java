package com.school.digitisation.controller;

import com.school.digitisation.dto.CreatePaymentRequest;
import com.school.digitisation.dto.PaymentResponse;
import com.school.digitisation.service.PaymentService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

  private final PaymentService paymentService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public PaymentResponse initiate(@Valid @RequestBody CreatePaymentRequest request) {
    return paymentService.initiatePayment(request);
  }

  @PostMapping("/{externalRef}/confirm")
  public PaymentResponse confirm(
      @PathVariable String externalRef,
      @RequestParam(defaultValue = "true") boolean success) {
    return paymentService.confirmPayment(externalRef, success);
  }

  @GetMapping
  public List<PaymentResponse> list() {
    return paymentService.listPayments();
  }
}
