package com.pluralsight;

public abstract class PremiumToppings extends Toppings {

    private boolean extra;
    private TacoType taco;

    public PremiumToppings(String name, boolean extra, TacoType taco) {
        super(name);

        this.extra = extra;
        this.taco = taco;
    }

    public boolean isExtra() {
        return extra;
    }
    public void setExtra(boolean extra) {
        this.extra = extra;
    }
    public TacoType getTaco() {
        return taco;
    }
    public void setTaco(TacoType taco) {
        this.taco = taco;
    }
}
