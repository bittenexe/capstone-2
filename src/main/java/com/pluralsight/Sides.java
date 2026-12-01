package com.pluralsight;

public class Sides extends Toppings {

    public Sides(String name) { super(name); }

    //region getPrice()
    @Override
    public double getPrice() {
        return 0;
    }
    //endregion
}
