package com.pluralsight.toppings;

import com.pluralsight.enums.Entree;

public class Meat extends PremiumToppings {

    public Meat(String name, boolean extra, Entree taco) {
        super(name, extra, taco);

    }

    //region getPrice()
    @Override
    public double getPrice() {

        if (this.getTaco() == Entree.SINGLE) {
            if (isExtra()) {
                return 1.00 + .50;
        }
            return 1.00;

        } else if (this.getTaco() == Entree.PLATE) {
            if (this.isExtra()) {
                return 2.00 + 1.00;
            }
            return 2.00;

        } else if (this.getTaco() == Entree.BURRITO) {
            if (this.isExtra()) {
                return 3.00 + 1.50;
            }
            return 3.00;
        }

        return 0;
        }
        //endregion
}




