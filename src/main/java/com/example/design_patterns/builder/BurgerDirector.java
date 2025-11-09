package com.example.design_patterns.builder;

public class BurgerDirector {
    private BurgerBuilder builder;

    public BurgerDirector(BurgerBuilder builder) {
        this.builder = builder;
    }

    public Burger makeBurger() {
        builder.addBun();
        builder.addPatty();
        builder.addCheese();
        builder.addSauce();
        return builder.getBurger();
    }
}