package com.pm.DesignPattrens.structural.flyweight;

public class main {
    public static void main(String[] args) {
        Forest forest = new Forest();
        for(int i =0;i<100;i++)
        {
            forest.PlantTree(i,i,"oak","Green","Rough");
           // forest.draw();
        }
        System.out.println("Planted 1 million trees.");

    }
}
