package com.pm.DesignPattrens.creational.Example1;

public class GSTInvoice implements Invoice{
    @Override
    public void generateInvoice() {
        System.out.println("Generating GST Invoice...");
    }
}
