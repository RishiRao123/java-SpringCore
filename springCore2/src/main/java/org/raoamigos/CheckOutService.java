package org.raoamigos;

public class CheckOutService {

    private final PaymentService paymentService;

    public CheckOutService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void checkOut(double amount) {
        paymentService.pay(amount);
    }
}
