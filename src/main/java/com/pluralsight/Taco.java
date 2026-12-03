package com.pluralsight;

import java.util.ArrayList;

public class Taco implements Items {

    private final Entree taco;
    private final ArrayList<Toppings> toppings;

    public Taco(Entree taco, Shell shell) {
        this.taco = taco;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Toppings topping) {
        this.toppings.add(topping);
    }

    public ArrayList<Toppings> getToppings() {
        return this.toppings;

    }

    //region Getters and Setters
    @Override
    public String getName() {
        return this.taco.name();
    }

    @Override
    public double getPrice() {

        double totalPrice = 0.00;

        if (this.taco == Entree.SINGLE) {
            totalPrice = 3.50;
        }

        if (this.taco == Entree.PLATE) {
                totalPrice = 5.00;
        }

        if (this.taco == Entree.BURRITO) {
                totalPrice = 8.50;
        }

        for (Toppings t : this.toppings) {
            totalPrice += t.getPrice();
        }
        return totalPrice;

        }
        //endregion
}


