package com.pm.DesignPattrens.creational.Factory.example1;

public class SpreadSheetDocument implements Document {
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
        System.out.println("save");
    }
}
