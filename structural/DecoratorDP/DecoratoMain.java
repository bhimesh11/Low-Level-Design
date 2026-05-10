package com.pm.DesignPattrens.structural.DecoratorDP;

 class DecoratorMain {

    public static void main(String[] args) {
        Pizza myPizza = new MargheritaPizza();
        myPizza =  new ExtraCheese(myPizza);
        myPizza =  new PannerPizza(myPizza);
        myPizza  = new Olive(myPizza);

        System.out.println( myPizza.description() + " " +myPizza.cost());
    }
}
