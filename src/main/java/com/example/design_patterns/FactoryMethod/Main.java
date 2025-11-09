package com.example.design_patterns.FactoryMethod;

public class Main {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();

        Notification email = factory.createNotification("email");
        email.notifyUser();

        Notification sms = factory.createNotification("sms");
        sms.notifyUser();


    }
}

