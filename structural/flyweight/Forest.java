package com.pm.DesignPattrens.structural.flyweight;

import java.util.*;
import java.util.concurrent.ThreadFactory;

public class Forest {

    private List<Tree> trees = new ArrayList<>();

    public void PlantTree(int x , int y,String name, String color, String texture )
    {
        Tree tree = new Tree(x, y, TreeFactory.getTreeType(name,color,texture ));
        trees.add(tree);
    }
    public void draw() {
        for (Tree tree : trees) {
            tree.draw();
        }
    }
}
