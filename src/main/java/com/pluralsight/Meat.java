package com.pluralsight;

public class Meat extends PremiumToppings {

    public Meat(String name, boolean extra, TacoType taco) {
        super(name, extra, taco);

    }

    //region getPrice()
    @Override
    public double getPrice() {

        if (this.getTaco() == TacoType.SINGLE) {
            if (isExtra()) {
                return 1.00 + .50;
        }
            return 1.00;

        } else if (this.getTaco() == TacoType.PLATE) {
            if (this.isExtra()) {
                return 2.00 + 1.00;
            }
            return 2.00;

        } else if (this.getTaco() == TacoType.BURRITO) {
            if (this.isExtra()) {
                return 3.00 + 1.50;
            }
            return 3.00;
        }

        return 0;
        }
        //endregion
}




