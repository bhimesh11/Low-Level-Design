package com.pm.DesignPattrens.creational.Example1;

public interface RegionFactory {

    PaymentGateway createPaymentGateway(String gatewayType);
    Invoice createInvoice();
}
