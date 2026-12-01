package com.pluralsight;

public class Cheese extends PremiumToppings {

    public Cheese(String name, boolean extra, TacoType taco) {
        super(name, extra, taco);

    }

    //region Getters and Setters
    public double getPrice() {

        if (getTaco() == TacoType.SINGLE) {
            if (isExtra()) {
                return .75 + .30;
        }
        return .75;

        } else if (getTaco() == TacoType.PLATE) {
            if (isExtra()) {
                return 1.50 + .60;
        }
        return 1.50;

        } else if (getTaco() == TacoType.BURRITO) {
            if (isExtra()) {
                return 2.25 + .90;
        }
        return 2.25;
        }

        return 0;
    }
    //endregion
}

