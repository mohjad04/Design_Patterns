package com.example.design_patterns.state;

public class Main {

    public static void main(String[] args) {
        Order order = new Order(1001, 59.99);

        order.printStatus();
        order.confirm();
        order.printStatus();
        order.cancel();
        order.printStatus();
        order.confirm();
    }
}
