package com.pm.DesignPattrens.creational.Example1;

public class CheckoutService {

     private PaymentGateway paymentGateway;
     private Invoice invoice;
     private String gatewayType;

     public CheckoutService(RegionFactory factory, String gatewayType) {
        this.paymentGateway = factory.createPaymentGateway(gatewayType);
         this.gatewayType = gatewayType;
         this.invoice = factory.createInvoice();
     }
     public void completeOrder(double amount)
     {
         paymentGateway.processPayment(amount);
         invoice.generateInvoice();
     }
    public PaymentGateway getPaymentGateway() {
        return paymentGateway;
    }

    public void setPaymentGateway(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public String getGatewayType() {
        return gatewayType;
    }

    public void setGatewayType(String gatewayType) {
        this.gatewayType = gatewayType;
    }
}
