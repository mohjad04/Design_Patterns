package com.example.design_patterns.observer;

public class Main {
    public static void main(String[] args) {
        Order order = new Order(1001, 50.0);

        OrderObserver emailObserver = new EmailNotificationObserver();
        OrderObserver smsObserver = new SmsNotificationObserver();

        order.addObserver(emailObserver);
        order.addObserver(smsObserver);

        order.setPrice(55.0);
        order.confirm();
    }
}
