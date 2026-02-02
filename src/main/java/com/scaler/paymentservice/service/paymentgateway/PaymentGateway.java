package com.scaler.paymentservice.service.paymentgateway;

import org.springframework.stereotype.Service;

@Service
public interface PaymentGateway {

    String generatePaymentLink(String orderId, String email, String phoneNumber, Long amount);
}
