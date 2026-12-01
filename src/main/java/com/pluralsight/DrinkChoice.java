package com.pluralsight;

public class DrinkChoice implements Items {

    private String name;
    private DrinkSize size;

    public DrinkChoice(String name, DrinkSize size) {
        this.name = name;
        this.size = size;
    }

    //region Getters and Setters
    @Override
    public String getName() {
        return this.name;
    }
    public DrinkSize getSize() {
        return this.size;
    }

    @Override
    public double getPrice() {

        if (this.size == DrinkSize.SMALL) {
            return 2.00;
        } else if (this.size == DrinkSize.MEDIUM) {
            return 2.50;
        } else if (this.size == DrinkSize.LARGE) {
            return 3.00;
        }
        return 0;
    }
    //endregion

}
