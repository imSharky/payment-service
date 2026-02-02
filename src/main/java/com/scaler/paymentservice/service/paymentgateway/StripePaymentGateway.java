package com.scaler.paymentservice.service.paymentgateway;

import com.stripe.Stripe;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StripePaymentGateway implements PaymentGateway {
    @Value("${stripe.key.secret}")
    private String apiKey;

    @Override
    public String generatePaymentLink(String orderId, String email, String phoneNumber, Long amount) {
        Stripe.apiKey = apiKey;
        try {
            //  Create Price
            Map<String, Object> priceParams = new HashMap<>();
            priceParams.put("unit_amount", amount * 100); // INR → paise
            priceParams.put("currency", "inr");

            Map<String, Object> productData = new HashMap<>();
            productData.put("name", "Burnol");
            priceParams.put("product_data", productData);

            Price price = Price.create(priceParams);

            //  Line items
            Map<String, Object> lineItem = new HashMap<>();
            lineItem.put("price", price.getId());
            lineItem.put("quantity", 1);

            List<Object> lineItems = new ArrayList<>();
            lineItems.add(lineItem);

            //  PaymentLink params
            Map<String, Object> paymentLinkParams = new HashMap<>();
            paymentLinkParams.put("line_items", lineItems);

            Map<String, Object> redirect = new HashMap<>();
            redirect.put("url", "https://scaler.com?payment_id={CHECKOUT_SESSION_ID}");

            Map<String, Object> afterCompletion = new HashMap<>();
            afterCompletion.put("type", "redirect");
            afterCompletion.put("redirect", redirect);

            paymentLinkParams.put("after_completion", afterCompletion);

            //  Create PaymentLink
            PaymentLink paymentLink = PaymentLink.create(paymentLinkParams);

            return paymentLink.getUrl(); // ✅ safe

        } catch (Exception e) {
            System.out.println(e.toString());
            return "something is wrong";
        }
    }
}
