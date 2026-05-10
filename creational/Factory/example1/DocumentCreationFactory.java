package com.pm.DesignPattrens.creational.Factory.example1;

import java.util.Scanner;

public class DocumentCreationFactory {



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the file: ");
        String fileName = sc.nextLine();
        Application app = ApplicationFactory.createApplication(fileName);
        app.newDocument();
    }
}
