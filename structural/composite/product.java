package com.pm.DesignPattrens.structural.composite;

public class product implements  CartItem{

    private String name;
    private double price;

    public product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + name);
    }
}
