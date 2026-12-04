package com.pluralsight.toppings;

public class RegularToppings extends Toppings {

    public RegularToppings(String name) {
        super(name);
    }

    //region getPrice
    @Override
    public double getPrice() {
        return 0;
    }
    //endregion
}

