package com.pm.DesignPattrens.structural.DecoratorDP;

public abstract class PizzaDecorator implements Pizza {
   protected Pizza pizza;

    public PizzaDecorator(Pizza pizza)
    {
        this.pizza = pizza;
    }
}
