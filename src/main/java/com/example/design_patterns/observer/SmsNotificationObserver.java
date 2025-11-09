package com.example.design_patterns.observer;

public class SmsNotificationObserver implements OrderObserver {

    @Override
    public void update(Order order) {
        System.out.println("[SMS] Order " + order.getOrderId()
                + " changed. Price: " + order.getPrice()
                + ", Confirmed: " + order.isConfirmed());
    }
}
