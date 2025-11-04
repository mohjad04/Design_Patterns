package com.example.design_patterns.state;

public class ConfirmedState implements OrderState {
    @Override
    public void confirm(Order order) {
        System.out.println("Order already confirmed.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Cancelling confirmed order...");
        order.setState(new CancelledState());
    }

    @Override
    public void printStatus() {
        System.out.println("Order is confirmed and being processed.");
    }
}
