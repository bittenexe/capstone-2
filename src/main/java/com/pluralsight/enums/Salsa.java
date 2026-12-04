package com.pluralsight.enums;

public enum Salsa {
    SALSA_VERDE("Salsa Verde"),
    SALSA_ROJA("Salsa Roja"),
    PICO_DE_GALLO("Pico de Gallo"),
    HABANERO("Habanero"),
    CHIPOTLE("Chipotle");

    private String name;

    Salsa(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}