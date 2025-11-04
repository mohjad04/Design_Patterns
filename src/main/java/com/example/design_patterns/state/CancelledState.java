package com.example.design_patterns.state;

public class CancelledState implements OrderState {
    @Override
    public void confirm(Order order) {
        System.out.println("Cannot confirm a cancelled order.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order is already cancelled.");
    }

    @Override
    public void printStatus() {
        System.out.println("Order has been cancelled.");
    }
}
