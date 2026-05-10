package com.pm.DesignPattrens.creational.Factory.example1;

public class ApplicationFactory {

    public static Application createApplication(String type) {
        if (type.equals("text")) {
            return new TextApplication();
        } else if (type.equals("excel")) {
            return new SpreadSheetApplication();
        }
        throw new IllegalArgumentException();
    }
}

