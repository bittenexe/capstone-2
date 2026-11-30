package com.pluralsight;

public class Sauce extends Toppings {

    public Sauce(SalsaType salsa) {
        super(salsa.name());
    }

    public double getPrice() {
        return 0;
    }
}
