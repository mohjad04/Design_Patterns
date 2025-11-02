package com.example.design_patterns.strategy;

import com.example.design_patterns.strategy.discountStrategies.CustomerTypeStartegy;

public class OrderManager {

    private CustomerTypeStartegy customerTypeStartegy;

    public void setCustomerTypeStartegy(CustomerTypeStartegy customerTypeStartegy2) {
        customerTypeStartegy = customerTypeStartegy2;
        System.out.println(customerTypeStartegy.getClass().getName());
    }

    public Order createOrder(Customer customer,double price) {
        Order order = new Order(price);
        order.setFinalPrice(customerTypeStartegy.getDiscount(price));
        return order;
    }


}
