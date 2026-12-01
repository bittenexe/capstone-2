package com.pluralsight;

import java.util.ArrayList;

public class Taco implements Items {

    private TacoType taco;
    private ShellType shell;
    private ArrayList<Toppings> toppings;

    public Taco(TacoType taco, ShellType shell) {
        this.taco = taco;
        this.shell = shell;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Toppings topping) {
        toppings.add(topping);
    }

    public ArrayList<Toppings> getToppings() {
        return toppings;
    }

    public String getName() {
        return taco.name();
    }

    public double getPrice() {

        double totalPrice = 0.00;

        if (taco == TacoType.SINGLE) {
            totalPrice = 3.50;
        }

        if (taco == TacoType.PLATE) {
                totalPrice = 5.00;
        }

        if (taco == TacoType.BURRITO) {
                totalPrice = 8.50;
        }

        for (Toppings t : this.toppings) {
            totalPrice += t.getPrice();
        }
        return totalPrice;

        }
    }


