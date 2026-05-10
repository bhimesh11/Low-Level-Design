package com.pm.DesignPattrens.creational.Factory.example1;

abstract class Application {

    abstract Document createDocument();
    public void newDocument()
    {
        Document doc = createDocument();
        doc.save();
    }
}
