package com.pluralsight.toppings;

import com.pluralsight.enums.Entree;

public abstract class PremiumToppings extends Toppings {

    private boolean extra;
    private Entree taco;

    public PremiumToppings(String name, boolean extra, Entree taco) {
        super(name);

        this.extra = extra;
        this.taco = taco;
    }

    //region Getters and Setters
    public boolean isExtra() {
        return this.extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    public Entree getTaco() {
        return this.taco;
    }

    public void setTaco(Entree taco) {
        this.taco = taco;
    }

    @Override
    public String getDetails() {
        if (this.isExtra()) {
            return this.getName() + " (Extra)";
        }
        return this.getName();
    }
    //endregion
}
