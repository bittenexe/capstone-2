package com.pluralsight;

import java.util.ArrayList;

public class Order {

    private ArrayList<Items> items = new ArrayList<>();

    public void addItems(Items item) {
        this.items.add(item);
    }

    //region Getters and this.isEmpty()
    public double getTotal() {
        double total = 0;

        for (Items i : this.items) {
            total += i.getPrice();
        }

        return total;
    }

    public ArrayList<Items> getItems() {
        return this.items;
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }
    //endregion

}