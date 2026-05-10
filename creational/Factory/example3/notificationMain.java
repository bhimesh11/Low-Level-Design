package com.pm.DesignPattrens.creational.Factory.example3;

import java.util.Scanner;

public class notificationMain
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       String type = sc.nextLine();

        notification notification    = notificationFactory.getNotified(type);
        notification.send("1234");
    }
}
