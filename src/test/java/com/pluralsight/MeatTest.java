package com.pluralsight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MeatTest {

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

}