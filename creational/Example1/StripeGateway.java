package com.pm.DesignPattrens.creational.Example1;

public class StripeGateway implements PaymentGateway{
    @Override
    public void processPayment(Double amount) {
        System.out.println("payment amount is " + amount);
    }
}
