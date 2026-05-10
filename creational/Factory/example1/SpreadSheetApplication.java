package com.pm.DesignPattrens.creational.Factory.example1;

public class SpreadSheetApplication extends Application {
    @Override
    Document createDocument() {
        return new SpreadSheetDocument();
    }
}
