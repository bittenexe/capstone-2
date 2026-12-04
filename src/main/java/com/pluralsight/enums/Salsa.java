package com.pluralsight.enums;

public enum Salsa {
    SALSA_VERDE("Salsa Verde"),
    SALSA_ROJA("Salsa Roja"),
    CHIPOTLE("Chipotle"),
    HABANERO("Habanero"),
    EXTRA_HOT("Extra Hot");

    private String name;

    Salsa(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}