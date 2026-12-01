package com.pluralsight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MeatTest {

    // Testing base Meat pricing
    @Test
    public void testSingleMeatPrice() {
        Meat meat1 = new Meat("Carne Asada", false, TacoType.SINGLE);
        assertEquals(1.00, meat1.getPrice(), 0.001);
    }

    @Test
    public void testPlateMeatPrice() {
        Meat meat1 = new Meat("Pollo", false, TacoType.PLATE);
        assertEquals(2.00, meat1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoMeatPrice() {
        Meat meat1 = new Meat("Chorizo", false, TacoType.BURRITO);
        assertEquals(3.00, meat1.getPrice(), 0.001);
    }


    // Testing extra meat pricing
    @Test
    public void testSingleExtraMeatPrice() {
        Meat meat1 = new Meat("Carne Asada", true, TacoType.SINGLE);
        assertEquals(1.50, meat1.getPrice(), 0.001);
    }

    @Test
    public void testPlateExtraMeatPrice() {
        Meat meat1 = new Meat("Pollo", true, TacoType.PLATE);
        assertEquals(3.00, meat1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoExtraMeatPrice() {
        Meat meat1 = new Meat("Chorizo", true, TacoType.BURRITO);
        assertEquals(4.50, meat1.getPrice(), 0.001);
    }

}