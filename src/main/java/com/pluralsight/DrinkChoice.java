package com.pluralsight;

public class DrinkChoice implements Items {

    private String name;
    private DrinkSize size;

    public DrinkChoice(String name, DrinkSize size) {
        this.name = name;
        this.size = size;
    }

    //region Getters and Setters
    public String getName() {
        return name;
    }
    public DrinkSize getSize() {
        return size;
    }
    public double getPrice() {

        if (size == DrinkSize.SMALL) {
            return 2.00;
        } else if (size == DrinkSize.MEDIUM) {
            return 2.50;
        } else if (size == DrinkSize.LARGE) {
            return 3.00;
        }
        return 0;
    }
    //endregion

}
