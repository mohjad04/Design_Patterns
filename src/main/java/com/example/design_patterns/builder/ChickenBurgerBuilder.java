package com.example.design_patterns.builder;

public class ChickenBurgerBuilder implements BurgerBuilder {
    private Burger burger = new Burger();

    public void addBun() { burger.setBun("Sesame Bun"); }
    public void addPatty() { burger.setPatty("Chicken Patty"); }
    public void addCheese() { burger.setCheese("Cheddar"); }
    public void addSauce() { burger.setSauce("Mayo"); }
    public Burger getBurger() { return burger; }
}
