package com.pm.DesignPattrens.creational.prototype;

public class MainPrototype {

    public static void main(String[] args) {
        EmailTemplate welcomeEmail = EmailTemplateRegistry.getEmailTemplate("Welcome");
        welcomeEmail.setContent("Hi Alice, welcome to TUF Premium!");
        welcomeEmail.send("alice@example.com");

        EmailTemplate welcomeEmail2 = EmailTemplateRegistry.getEmailTemplate("welcome");
        welcomeEmail2.setContent("Hi Bob, thanks for joining!");
        welcomeEmail2.send("bob@example.com");

    }
}
