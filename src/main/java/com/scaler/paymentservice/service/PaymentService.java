package com.scaler.paymentservice.service;

import com.scaler.paymentservice.service.paymentgateway.PaymentGateway;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private PaymentGatewayChooserStrategy paymentGatewayChooserStrategy;
    public PaymentService(PaymentGatewayChooserStrategy paymentGatewayChooserStrategy) {
        this.paymentGatewayChooserStrategy = paymentGatewayChooserStrategy;
    }

    public String initiatePayment(String orderId, String email, String phoneNumber, Long amount){
        //Order order = orderService.getOrderDetails(orderId)
        //Long amount = order.getAmount()  this is will be fetch from 3rd party api orderservice
        //String orderId, String email, String phoneNumber, Long amount fetch from orderservice
        //Long amount = 1010L;
        PaymentGateway paymentGateway = paymentGatewayChooserStrategy.getBestPaymentGateway(); //if one paymentgateway is down choose another payment to make service available

        return paymentGateway.generatePaymentLink(orderId, email, phoneNumber, amount);
    }
}
