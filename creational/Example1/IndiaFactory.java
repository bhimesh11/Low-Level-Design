package com.pm.DesignPattrens.creational.Example1;

public class IndiaFactory implements RegionFactory {



    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {

        if(gatewayType.equalsIgnoreCase("Razorpay")) {
        //    return new RazorpayGateway();
        }else if(gatewayType.equalsIgnoreCase("PayU")) {
            return new PayuGateway();
        }
        throw new IllegalArgumentException();
    }

    @Override
    public Invoice createInvoice() {
        return new GSTInvoice();
    }


}
