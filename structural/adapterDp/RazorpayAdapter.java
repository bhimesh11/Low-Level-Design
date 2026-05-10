package com.pm.DesignPattrens.structural.adapterDp;



public class RazorpayAdapter implements PaymenyGateway {

    private razorPayAPI razorPayAPI;

    public RazorpayAdapter() {
        this.razorPayAPI = new razorPayAPI();
    }
    @Override
    public void pay(String orderId, Double amount) {
        razorPayAPI.makePayment(orderId,amount);
    }

}
