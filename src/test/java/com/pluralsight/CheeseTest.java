package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheeseTest {

    // Testing base Cheese pricing
    @Test
    public void testSingleCheesePrice() {
        Cheese cheese1 = new Cheese("Queso fresco", false, TacoType.SINGLE);
        assertEquals(0.75, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testPlateCheesePrice() {
        Cheese cheese1 = new Cheese("Oaxaca", false, TacoType.PLATE);
        assertEquals(1.50, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoCheesePrice() {
        Cheese cheese1 = new Cheese("Cotija", false, TacoType.BURRITO);
        assertEquals(2.25, cheese1.getPrice(), 0.001);
    }

    // Testing extra Cheese pricing
    @Test
    public void testSingleExtraCheesePrice() {
        Cheese cheese1 = new Cheese("Queso fresco", true, TacoType.SINGLE);
        assertEquals(1.05, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testPlateExtraCheesePrice() {
        Cheese cheese1 = new Cheese("Oaxaca", true, TacoType.PLATE);
        assertEquals(2.10, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoExtraCheesePrice() {
        Cheese cheese1 = new Cheese("Cotija", true, TacoType.BURRITO);
        assertEquals(3.15, cheese1.getPrice(), 0.001);
    }

}