package com.pluralsight.toppings;

import com.pluralsight.enums.Salsa;

public class Sauce extends Toppings {

    public Sauce(Salsa salsa) {
        super(salsa.getName());
    }
    //region getPrice()
    @Override
    public double getPrice() {
        return 0;
    }
    //endregion

}
