package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private ArrayList<DrinkChoice> drinks = new ArrayList<>();

    public void addDrink(DrinkChoice drinkChoice) {
        this.drinks.add(drinkChoice);
    }


    public double getTotal() {
        double total = 0;

        for(DrinkChoice d : this.drinks) {
            total += d.getPrice();
        }

        return total;
    }

}
