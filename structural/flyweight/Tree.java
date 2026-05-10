package com.pm.DesignPattrens.structural.flyweight;
import com.pm.DesignPattrens.structural.flyweight.*;
public class Tree {
    private int x;
    private int y;
    private Treetype treetype;

    public Tree(int x, int y, Treetype treetype) {
        this.x = x;
        this.y = y;
        this.treetype = treetype;
    }

    public void draw()
    {
        treetype.draw();
    }
}
