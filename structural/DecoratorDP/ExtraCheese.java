package com.pm.DesignPattrens.structural.DecoratorDP;

public class ExtraCheese extends PizzaDecorator {

    public ExtraCheese(Pizza pizza)
    {
        super(pizza);
    }

    @Override
    public String description() {
        return pizza.description() + "pizza with ExtraCheese";
    }

    @Override
    public Double cost() {
        return pizza.cost() + 50.0;
    }
}
