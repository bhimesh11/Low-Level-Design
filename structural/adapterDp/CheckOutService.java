package com.pm.DesignPattrens.structural.adapterDp;

public class CheckOutService {

    private PaymenyGateway paymenyGateway;
    public CheckOutService(PaymenyGateway paymenyGateway) {
        this.paymenyGateway = paymenyGateway;
    }
    public void checkOut(String orderId, double amount) {
        paymenyGateway.pay(orderId,amount);
    }
}
