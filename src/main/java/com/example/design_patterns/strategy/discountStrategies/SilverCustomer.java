package com.example.design_patterns.strategy.discountStrategies;

public class SilverCustomer implements CustomerTypeStartegy{


    @Override
    public double getDiscount(double price) {
        if(price > 100){
            price *= 0.1;
        }
        return price;
    }
}
