package com.pluralsight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MeatTest {

    @Test
    public void testSingleMeatPrice() {
        Meat meat1 = new Meat("Carne Asada", false, TacoType.SINGLE);
        assertEquals(1.00, meat1.getPrice(), 0.001);
    }

}