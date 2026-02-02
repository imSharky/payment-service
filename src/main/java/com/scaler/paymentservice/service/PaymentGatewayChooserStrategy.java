package com.scaler.paymentservice.service;

import com.scaler.paymentservice.service.paymentgateway.PaymentGateway;
import com.scaler.paymentservice.service.paymentgateway.RazorpayPaymentGateway;
import com.scaler.paymentservice.service.paymentgateway.StripePaymentGateway;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PaymentGatewayChooserStrategy {
    private RazorpayPaymentGateway razorpayPaymentGateway;
    private StripePaymentGateway stripePaymentGateway;

    public PaymentGatewayChooserStrategy(RazorpayPaymentGateway razorpayPaymentGateway, StripePaymentGateway stripePaymentGateway) {
        this.razorpayPaymentGateway = razorpayPaymentGateway;
        this.stripePaymentGateway = stripePaymentGateway;
    }

    public PaymentGateway getBestPaymentGateway() {
//        int randomInt = new Random().nextInt();
//        if(randomInt % 2 == 0){
//            return razorpayPaymentGateway;
//        }
//        else {
//            return stripePaymentGateway;
//        }
        //return razorpayPaymentGateway;
        return stripePaymentGateway;
    }
}
