package com.pm.DesignPattrens.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class CompositeMain {

    public static void main(String[] args) {
        CartItem book = new product("Atomic habbits",499);
        CartItem phone = new product("Iphone 15 pro max",120000);
        CartItem earbuds = new product("AirPods", 15999);
        CartItem charger = new product("20W Charger", 1999);

        ProductBundle iphoneCombo = new ProductBundle("iPhone Essentials Combo");
        iphoneCombo.addItem(phone);
        iphoneCombo.addItem(earbuds);
        iphoneCombo.addItem(charger);

        ProductBundle schoolKit = new ProductBundle("Back to School Kit");
        schoolKit.addItem(new product("Back to School Kit", 1999));
       // schoolKit.addItem(book);

        List<CartItem> cart = new ArrayList<>();
        cart.add(iphoneCombo);
        cart.add(book);
        cart.add(schoolKit);

        double total =0;
        for(CartItem c : cart) {

            c.display(" ");
            total = total + c.getPrice();

        }
        System.out.println(" total price " + total);

    }
}
