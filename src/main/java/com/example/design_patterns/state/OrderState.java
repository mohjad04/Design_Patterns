package com.example.design_patterns.state;

public interface OrderState {
    void confirm(Order order);
    void cancel(Order order);
    void printStatus();
}
