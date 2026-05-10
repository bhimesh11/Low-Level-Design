package com.pm.DesignPattrens.creational.Factory.example3;

public class email implements notification{
    @Override
    public void send(String message) {
        System.out.println("Email sent to "+message);
    }
}
