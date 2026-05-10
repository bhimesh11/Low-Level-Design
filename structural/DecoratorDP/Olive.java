package com.pm.DesignPattrens.structural.DecoratorDP;

public class Olive extends  PizzaDecorator{

    public Olive(Pizza pizza) {
        super(pizza);
    }
    @Override
    public String description() {
        return pizza.description() + " with Olives";
    }

    @Override
    public Double cost() {
        return pizza.cost() + 50.0;
    }
}
