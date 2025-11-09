package com.example.design_patterns.observer;

public class EmailNotificationObserver implements OrderObserver {

    @Override
    public void update(Order order) {
        System.out.println("[EMAIL] Order " + order.getOrderId()
                + " changed. Price: " + order.getPrice()
                + ", Confirmed: " + order.isConfirmed());
    }
}
