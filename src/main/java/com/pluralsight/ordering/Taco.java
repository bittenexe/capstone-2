package com.pluralsight.ordering;

import com.pluralsight.enums.Entree;
import com.pluralsight.enums.Shell;
import com.pluralsight.toppings.Toppings;

import java.util.ArrayList;

public class Taco implements Items {

    private final Entree taco;
    private final Shell shell;
    private boolean covered;

    private final ArrayList<Toppings> toppings;

    public Taco(Entree taco, Shell shell) {
        this.taco = taco;
        this.shell = shell;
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
        return this.taco.getName();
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

    public boolean isCovered() {
        return covered;
    }

    public void setCovered(boolean covered) {
        this.covered = covered;
    }

    public String getDetails() {
        String details = "  Shell: " + this.shell.getName() + "\n";

        for (Toppings topping : this.toppings) {
            details += "  " + topping.getDetails() + "\n";
        }

        if (this.isCovered()) {
            details += "  Covered in salsa and queso: Yes\n";
        } else {
            details += "  Covered in salsa and queso: No\n";
        }

        return details;
    }
    //endregion
}









