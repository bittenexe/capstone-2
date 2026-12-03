package com.pluralsight;

public enum Size {
    SMALL("Small"),
    MEDIUM("Medium"),
    LARGE("Large");

    private String name;

    Size(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}