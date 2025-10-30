package com.example.design_patterns.strategy.discountStrategies;

public class GoldCustomer implements CustomerTypeStartegy {

    @Override
    public double getDiscount(double price) {
        if (price > 100){
            price *= 0.2;
        }
        return price;
    }
}
