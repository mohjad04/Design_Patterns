package com.example.design_patterns.builder;

public class Main {
    public static void main(String[] args) {
        BurgerBuilder builder = new ChickenBurgerBuilder();
        BurgerDirector director = new BurgerDirector(builder);
        Burger burger = director.makeBurger();
        System.out.println(burger);
    }
}