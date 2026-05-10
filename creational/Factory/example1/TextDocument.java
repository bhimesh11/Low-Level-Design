package com.pm.DesignPattrens.creational.Factory.example1;

public class TextDocument implements Document{
    @Override
    public void open() {
        System.out.println("open");
    }

    @Override
    public void close() {
        System.out.println("close");
    }

    @Override
    public void save() {
        System.out.println("Save");
    }
}
