package com.pm.DesignPattrens.structural.adapterDp;

public class main {
    public static void main(String[] args) {

        CheckOutService co = new CheckOutService(new RazorpayAdapter());
        co.checkOut("12",1788);
    }
}
