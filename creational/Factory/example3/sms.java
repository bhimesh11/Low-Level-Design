package com.pm.DesignPattrens.creational.Factory.example3;

public class sms implements notification{
    @Override
    public void send(String message) {

        System.out.println("Printing    " + message);
    }
}
