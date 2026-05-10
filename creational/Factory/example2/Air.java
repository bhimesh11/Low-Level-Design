package com.pm.DesignPattrens.creational.Factory.example2;

public class Air implements Logistics {
    @Override
    public void send() {
        System.out.println("Hi from Air Services");
    }
}
