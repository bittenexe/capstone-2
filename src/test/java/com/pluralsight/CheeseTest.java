package com.pluralsight;

import com.pluralsight.enums.Entree;
import com.pluralsight.toppings.Cheese;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheeseTest {

    // Testing base Cheese pricing
    @Test
    public void testSingleCheesePrice() {
        Cheese cheese1 = new Cheese("Queso fresco", false, Entree.SINGLE);
        assertEquals(0.75, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testPlateCheesePrice() {
        Cheese cheese1 = new Cheese("Oaxaca", false, Entree.PLATE);
        assertEquals(1.50, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoCheesePrice() {
        Cheese cheese1 = new Cheese("Cotija", false, Entree.BURRITO);
        assertEquals(2.25, cheese1.getPrice(), 0.001);
    }

    // Testing extra Cheese pricing
    @Test
    public void testSingleExtraCheesePrice() {
        Cheese cheese1 = new Cheese("Queso fresco", true, Entree.SINGLE);
        assertEquals(1.05, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testPlateExtraCheesePrice() {
        Cheese cheese1 = new Cheese("Oaxaca", true, Entree.PLATE);
        assertEquals(2.10, cheese1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoExtraCheesePrice() {
        Cheese cheese1 = new Cheese("Cotija", true, Entree.BURRITO);
        assertEquals(3.15, cheese1.getPrice(), 0.001);
    }

}