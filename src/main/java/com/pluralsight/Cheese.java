package com.pluralsight;

public class Cheese extends PremiumToppings {

    public Cheese(String name, boolean extra, TacoType taco) {
        super(name, extra, taco);

    }

    //region Getters and Setters
    public double getPrice() {

        if (getTaco() == TacoType.SINGLE) {
            return .75;
        } else if (getTaco() == TacoType.PLATE) {
            return 1.50;
        } else if (getTaco() == TacoType.BURRITO) {
            return 2.25;
        }
        return 0;
    }
    //endregion
}

