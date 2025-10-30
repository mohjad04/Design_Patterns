package com.example.design_patterns.strategy;

public class Order {
    private static long counter = 0;
    private long orderId;
    private double price;
    private double finalPrice;

    public Order(double price) {
        this.orderId = counter++;
        this.price = price;
    }

    public long getOrderId() {
        return orderId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getFinalPrice() {
        return finalPrice;
    }
    public void setFinalPrice(double discount) {
        this.finalPrice = price - discount;
    }
}
