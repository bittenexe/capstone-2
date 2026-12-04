package com.pluralsight;

import com.pluralsight.enums.Entree;
import com.pluralsight.toppings.Meat;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MeatTest {

    // Testing base Meat pricing
    @Test
    public void testSingleMeatPrice() {
        Meat meat1 = new Meat("Carne Asada", false, Entree.SINGLE);
        assertEquals(1.00, meat1.getPrice(), 0.001);
    }

    @Test
    public void testPlateMeatPrice() {
        Meat meat1 = new Meat("Pollo", false, Entree.PLATE);
        assertEquals(2.00, meat1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoMeatPrice() {
        Meat meat1 = new Meat("Chorizo", false, Entree.BURRITO);
        assertEquals(3.00, meat1.getPrice(), 0.001);
    }


    // Testing extra meat pricing
    @Test
    public void testSingleExtraMeatPrice() {
        Meat meat1 = new Meat("Carne Asada", true, Entree.SINGLE);
        assertEquals(1.50, meat1.getPrice(), 0.001);
    }

    @Test
    public void testPlateExtraMeatPrice() {
        Meat meat1 = new Meat("Pollo", true, Entree.PLATE);
        assertEquals(3.00, meat1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoExtraMeatPrice() {
        Meat meat1 = new Meat("Chorizo", true, Entree.BURRITO);
        assertEquals(4.50, meat1.getPrice(), 0.001);
    }

}