package com.pm.DesignPattrens.creational.Builderpattren;

import java.util.List;

class BurgerMeal {
    private final String bun;
    private final String patty;
    private final String sides;
    private final boolean cheese;
    private final String drinks;
    private final List<String> toppings;

    public BurgerMeal(BurgerBuilder burgerBuilder) {
        this.bun = burgerBuilder.bun;
        this.patty = burgerBuilder.patty;
        this.sides = burgerBuilder.sides;
        this.cheese = burgerBuilder.cheese;
        this.drinks = burgerBuilder.drinks;
        this.toppings = burgerBuilder.toppings;
    }

    public static class BurgerBuilder {
        // private String bun;
        private final String bun;
        private final String patty;
        private String sides;
        private boolean cheese;
        private String drinks;
        private List<String> toppings;

        public BurgerBuilder(String bun, String patty) {
            this.bun = bun;
            this.patty = patty;
        }

        public BurgerBuilder withCheese(boolean cheese) {
            this.cheese = cheese;
            return this;
        }

        public BurgerBuilder withDrinks(String drinks) {
            this.drinks = drinks;
            return this;
        }
        public BurgerBuilder withToppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        public BurgerBuilder withSides(String sides) {
            this.sides = sides;
            return this;
        }

            public BurgerMeal buid ()
            {
                return new BurgerMeal(this);
            }
        }
    }

    class Main{
        public static void main(String[] args) {
            BurgerMeal plainBurger = new BurgerMeal.BurgerBuilder("wheat","veg").withCheese(true).buid();
            
        }
}
