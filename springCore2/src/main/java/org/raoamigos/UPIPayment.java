package org.raoamigos;


public class UPIPayment implements PaymentService{

    @Override
    public void pay(double amount) {
        System.out.println("UPI payment service : " + amount);
    }

}
