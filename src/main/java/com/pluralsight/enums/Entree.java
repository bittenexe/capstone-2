package com.pluralsight.enums;

public enum Entree {
    SINGLE("Single Tacomb"),
    PLATE("3 Blood Platelet"),
    BURRITO("Buried-to");

    private String name;

    Entree(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}