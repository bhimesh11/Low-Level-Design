package com.pm.DesignPattrens.structural.flyweight;

public class Treetype {
    private String name;
    private String color;
    private String texture;

    public Treetype(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }


    public void draw() {
        System.out.println( "Treetype{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", texture='" + texture + '\'' +
                '}');
    }
}
