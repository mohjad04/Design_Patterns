package com.example.design_patterns.builder;

public class Burger {
    private String bun;
    private String patty;
    private String cheese;
    private String sauce;

    public void setBun(String bun) { this.bun = bun; }
    public void setPatty(String patty) { this.patty = patty; }
    public void setCheese(String cheese) { this.cheese = cheese; }
    public void setSauce(String sauce) { this.sauce = sauce; }

    @Override
    public String toString() {
        return "Burger with " + bun + ", " + patty + ", " + cheese + ", " + sauce;
    }
}