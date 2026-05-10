package com.pm.DesignPattrens.creational.prototype;

import java.util.HashMap;
import java.util.Map;

public class EmailTemplateRegistry {

    private static final Map<String, EmailTemplate> emailTemplates = new HashMap<>();

    static{
        emailTemplates.put("Welcome", new WelcomeEmail());
    }
    public static EmailTemplate getEmailTemplate(String email){
        return emailTemplates.get(email).clone();
    }
}
