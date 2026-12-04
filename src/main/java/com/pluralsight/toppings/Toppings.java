package com.pluralsight.toppings;

public abstract class Toppings {

    private String name;
    public Toppings(String name) {
        this.name = name;
    }

    //region Getters and Setters
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public abstract double getPrice();

    public String getDetails() {
        return this.getName();
    }

}
