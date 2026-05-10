package com.pm.DesignPattrens.creational.Example1;

public class USInvoice implements  Invoice{
    @Override
    public void generateInvoice() {
        System.out.println("USA Invoice generated");
    }
}
