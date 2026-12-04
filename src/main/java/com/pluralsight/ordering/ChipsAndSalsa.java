package com.pluralsight.ordering;

import com.pluralsight.enums.Salsa;

public class ChipsAndSalsa implements Items {

    private Salsa salsa;
    private static final double SALSA_PRICE = 1.50;

    public ChipsAndSalsa(Salsa salsa) {
        this.salsa = salsa;
    }

    //region Getters and Setters
    @Override
    public String getName() {
        return "Crypts and Salsa (" + this.salsa.getName() + ")";
    }

    @Override
    public double getPrice() {
        return SALSA_PRICE;
    }

    public String getDetails() {
        return "";
    }
    //endregion
}


