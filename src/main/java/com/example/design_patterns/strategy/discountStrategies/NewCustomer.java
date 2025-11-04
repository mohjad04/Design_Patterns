package com.example.design_patterns.strategy.discountStrategies;

public class NewCustomer implements CustomerTypeStartegy{
    @Override
    public double getDiscount(double price) {
        return price;
    }
}
