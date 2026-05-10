package com.pm.DesignPattrens.creational.Example1;

public class PaypalGateway implements PaymentGateway{
    @Override
    public void processPayment(Double amount) {
        System.out.println("Paypal Payment" + amount);
    }
}
