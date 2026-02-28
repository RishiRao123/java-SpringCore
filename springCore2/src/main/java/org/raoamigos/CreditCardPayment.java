package org.raoamigos;


public class CreditCardPayment implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("Credit Card payment service : " + amount);
    }

}
