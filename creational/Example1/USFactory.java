package com.pm.DesignPattrens.creational.Example1;

public class USFactory implements RegionFactory{
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        if(gatewayType.equalsIgnoreCase("Stripe")){
            return new StripeGateway();
        }else if(gatewayType.equalsIgnoreCase("Paypal")){
            return new PaypalGateway();
        }
        throw new IllegalArgumentException();
    }

    @Override
    public Invoice createInvoice() {
        return new USInvoice();

    }
}
