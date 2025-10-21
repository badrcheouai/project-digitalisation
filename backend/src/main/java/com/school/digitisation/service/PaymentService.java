package com.school.digitisation.service;

import com.school.digitisation.dto.CreatePaymentRequest;
import com.school.digitisation.dto.PaymentResponse;
import java.util.List;

public interface PaymentService {

  PaymentResponse initiatePayment(CreatePaymentRequest request);

  PaymentResponse confirmPayment(String externalReference, boolean success);

  List<PaymentResponse> listPayments();
}
