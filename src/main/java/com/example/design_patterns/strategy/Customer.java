package com.example.design_patterns.strategy;

public class Customer {
    private static long customerId = 0 ;
    private long id;
    private String name;
    private Enum type;


    public Customer(String name, Enum type) {
        this.id = customerId++;
        this.name = name;
        this.type = type;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Enum getType() {
        return type;
    }

    public void setType(Enum type) {
        this.type = type;
    }
}


