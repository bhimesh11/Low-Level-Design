package com.pm.DesignPattrens.structural.adapterDp;

public class PayUGateway implements PaymenyGateway{
    @Override
    public void pay(String orderId, Double amount) {
        System.out.println("Paid Rs." + amount + " using PayU for order: " + orderId);
    }
}
