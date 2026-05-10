package com.pm.DesignPattrens.structural.DecoratorDP;

public class MargheritaPizza implements Pizza {


    @Override
    public String description() {
        return "Margherita Pizza";
    }

    @Override
    public Double cost() {
        return 200.0;
    }
}
