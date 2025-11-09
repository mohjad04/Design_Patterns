package com.example.design_patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private double price;
    private boolean confirmed;

    private List<OrderObserver> observers = new ArrayList<>();

    public Order(int orderId, double price) {
        this.orderId = orderId;
        this.price = price;
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }

    public void setPrice(double price) {
        this.price = price;
        System.out.println("Order " + orderId + " price changed to " + price);
        notifyObservers();
    }

    public void confirm() {
        this.confirmed = true;
        System.out.println("Order " + orderId + " has been confirmed.");
        notifyObservers();
    }

    // --- getters ---
    public int getOrderId() {
        return orderId;
    }

    public double getPrice() {
        return price;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
