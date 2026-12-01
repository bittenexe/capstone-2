package com.pluralsight;

public class Meat extends PremiumToppings {

    public Meat(String name, boolean extra, TacoType taco) {
        super(name, extra, taco);

    }

    //region Getters and Setters
    public double getPrice() {

        if (getTaco() == TacoType.SINGLE) {
            if (isExtra()) {
                return 1.00 + .50;
        }
            return 1.00;

        } else if (getTaco() == TacoType.PLATE) {
            if (isExtra()) {
                return 2.00 + 1.00;
            }
            return 2.00;

        } else if (getTaco() == TacoType.BURRITO) {
            if (isExtra()) {
                return 3.00 + 1.50;
            }
            return 3.00;
        }

        return 0;
        }
    }
    //endregion


