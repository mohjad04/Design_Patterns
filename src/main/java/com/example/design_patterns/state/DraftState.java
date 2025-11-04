package com.example.design_patterns.state;

public class DraftState implements OrderState {
    @Override
    public void confirm(Order order) {
        System.out.println("Order confirmed!");
        order.setState(new ConfirmedState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order cancelled.");
        order.setState(new CancelledState());
    }

    @Override
    public void printStatus() {
        System.out.println("Order is in Draft state.");
    }
}
