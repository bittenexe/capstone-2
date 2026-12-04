package com.pluralsight.toppings;

import com.pluralsight.enums.Entree;

public class Cheese extends PremiumToppings {

    public Cheese(String name, boolean extra, Entree taco) {
        super(name, extra, taco);

    }

    //region getPrice()
    @Override
    public double getPrice() {

        if (this.getTaco() == Entree.SINGLE) {
            if (this.isExtra()) {
                return .75 + .30;
        }
        return .75;

        } else if (this.getTaco() == Entree.PLATE) {
            if (this.isExtra()) {
                return 1.50 + .60;
        }
        return 1.50;

        } else if (this.getTaco() == Entree.BURRITO) {
            if (this.isExtra()) {
                return 2.25 + .90;
        }
        return 2.25;
        }

        return 0;
    }
    //endregion
}

