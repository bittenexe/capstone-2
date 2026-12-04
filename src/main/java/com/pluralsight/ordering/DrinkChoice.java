package com.pluralsight.ordering;

import com.pluralsight.enums.Size;

public class DrinkChoice implements Items {

    private final String name;
    private final Size size;

    public DrinkChoice(String name, Size size) {
        this.name = name;
        this.size = size;
    }

    //region Getters and Setters
    @Override
    public String getName() {
        return this.size.getName() + " " + this.name;
    }

    @Override
    public double getPrice() {

        if (this.size == Size.SMALL) {
            return 2.00;
        } else if (this.size == Size.MEDIUM) {
            return 2.50;
        } else if (this.size == Size.LARGE) {
            return 3.00;
        }
        return 0;
    }

    public String getDetails() {
    return "";
    }


    //endregion

}