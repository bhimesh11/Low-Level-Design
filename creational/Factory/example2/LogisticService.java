package com.pm.DesignPattrens.creational.Factory.example2;

public class LogisticService {

    public void send(String mode) {
        Logistics logistics = LogisticFactory.getLogisticDetails(mode);
        logistics.send();
    }
}
