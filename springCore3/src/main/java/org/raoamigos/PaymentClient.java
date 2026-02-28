package org.raoamigos;


public class PaymentClient {

    private final String apiKey;

    public PaymentClient(String apiKey) {
        this.apiKey = apiKey;
    }

    public void process() {
        System.out.println("Payment client initialized with key: " + apiKey);
    }
}
