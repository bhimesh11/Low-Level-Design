package com.pm.DesignPattrens.structural.flyweight;

import java.util.*;

public class TreeFactory {

    static Map<String,Treetype> treetypeMap = new HashMap<>();

    public static Treetype getTreeType(String name, String color,String texture)
    {
        String key = name+"_"+color+"_"+texture;
        if(!treetypeMap.containsKey(key))
        {
            treetypeMap.put(key, new Treetype(name,color,texture));
        }return treetypeMap.get(key);
    }
}
