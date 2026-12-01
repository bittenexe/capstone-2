package com.pluralsight;

public class ChipsAndSalsa implements Items {

    private static final double SALSA_PRICE = 1.50;

    public ChipsAndSalsa() {
    }

    //region Getters and Setters
    @Override
    public String getName() {
        return "Chips and Salsa";
    }

    @Override
    public double getPrice() {
        return SALSA_PRICE;
    }
    //endregion
}


