package com.pm.DesignPattrens.structural.DecoratorDP;

public class PannerPizza extends PizzaDecorator {

    public PannerPizza(Pizza pizza)
    {
      super(pizza);
    }
    @Override
    public String description() {
        return  pizza .description() + "Pizza with Panner";
    }

    @Override
    public Double cost() {
        return pizza.cost()+ 90.0;
    }
}
