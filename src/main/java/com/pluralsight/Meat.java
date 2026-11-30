package com.pluralsight;

public class Meat extends PremiumToppings {

    public Meat(String name, boolean extra, TacoType taco) {
        super(name, extra, taco);

    }

    //region Getters and Setters
    public double getPrice() {

        if (getTaco() == TacoType.SINGLE) {
            return 1.00;
        } else if (getTaco() == TacoType.PLATE) {
            return 2.00;
        } else if (getTaco() == TacoType.BURRITO) {
            return 3.00;
        }
        return 0;
    }
    //endregion
}

