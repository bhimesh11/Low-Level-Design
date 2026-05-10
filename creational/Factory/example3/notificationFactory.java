package com.pm.DesignPattrens.creational.Factory.example3;

public class notificationFactory {

    public static notification getNotified(String type)
    {
        if(type.equals("sms")){
            return new sms();
        }else if   (type.equals("email")){
            return new email();
        }
        throw new IllegalArgumentException();
    }
}
