package org.raoamigos;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    private final PaymentClient paymentClient;

    public PaymentService(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }

    public void processPayment() {
        paymentClient.process();
        System.out.println("Payment processed");
    }
}
