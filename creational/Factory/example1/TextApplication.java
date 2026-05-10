package com.pm.DesignPattrens.creational.Factory.example1;

public class TextApplication extends Application {


    @Override
    Document createDocument() {
        return new TextDocument();
    }
}
