package com.pm.DesignPattrens.creational.Factory.example2;

import java.util.Scanner;

public class mainForLogisticService {

    public static void main(String[] args) {
       LogisticService logisticService = new LogisticService();
        Scanner sc = new Scanner(System.in);
        String mode = sc.nextLine();
       logisticService.send(mode);
      //A logisticService.send(mode);


    }
}
