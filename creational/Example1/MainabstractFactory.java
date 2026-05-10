package com.pm.DesignPattrens.creational.Example1;

import java.util.Scanner;

public class MainabstractFactory {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CheckoutService cs = new CheckoutService(new IndiaFactory(),"Razorpay");
        cs.completeOrder(1999);
    }
}
