package com.ecommercehub.service;

import com.ecommercehub.dto.PaymentRequest;
import com.ecommercehub.dto.PaymentResponse;

public interface PaymentService {
    PaymentResponse processPayment(PaymentRequest paymentRequest);
}
