package com.example.design_patterns.state;

public class Order {
    private int orderId;
    private double price;
    private OrderState state; // composition

    public Order(int orderId, double price) {
        this.orderId = orderId;
        this.price = price;
        this.state = new DraftState(); // default state
    }

    // delegate behavior to current state
    public void confirm() {
        state.confirm(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public void printStatus() {
        state.printStatus();
    }

    // getters & setters
    public int getOrderId() {
        return orderId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public OrderState getState() {
        return state;
    }

    public void setState(OrderState state) {
        this.state = state;
    }
}
