package com.pm.DesignPattrens.creational.Example1;

public class PayuGateway implements PaymentGateway {


    @Override
    public void processPayment(Double amount) {
        System.out.println("processPayment" + amount);
    }
}
