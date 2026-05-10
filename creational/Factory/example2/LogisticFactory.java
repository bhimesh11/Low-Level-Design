package com.pm.DesignPattrens.creational.Factory.example2;

public class LogisticFactory {

    public static Logistics getLogisticDetails(String mode) {
        if (mode.equalsIgnoreCase("Road")) {
            return new Road();
        } else if (mode.equalsIgnoreCase("Air")) {
            return new Air();
        }
        throw new IllegalArgumentException("UnKnow logistic Mode " + mode);
    }
}
