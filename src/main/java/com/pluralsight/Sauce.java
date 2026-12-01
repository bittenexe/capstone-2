package com.pluralsight;

public class Sauce extends Toppings {

    public Sauce(SalsaType salsa) {
        super(salsa.name());
    }

    //region getPrice()
    @Override
    public double getPrice() {
        return 0;
    }
    //endregion

}
