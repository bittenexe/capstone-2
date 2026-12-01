package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TacoTest {

    // Testing TacoType pricing
   @Test
    public void testSingleTacoPrice() {
       Taco taco1 = new Taco(TacoType.SINGLE, ShellType.CORN);
       assertEquals(3.50, taco1.getPrice(), 0.001);
   }

    @Test
    public void testPlateTacoPrice() {
        Taco taco1 = new Taco(TacoType.PLATE, ShellType.FLOUR);
        assertEquals(5.00, taco1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoPrice () {
       Taco taco1 = new Taco(TacoType.BURRITO, ShellType.BOWL);
       assertEquals(8.50,taco1.getPrice(), 0.001 );
    }

    //Creating taco objects and calling addTopping() to pass meat and cheese objects as arguments
    @ Test
    public void testTacoWithToppings() {
       Taco taco1 = new Taco(TacoType.SINGLE, ShellType.CORN);
       Meat meat1 = new Meat("Carne Asada", false, TacoType.SINGLE);
       Cheese cheese1 = new Cheese("Queso Fresco", false, TacoType.SINGLE);

       taco1.addTopping(meat1);
       taco1.addTopping(cheese1);

       assertEquals(5.25, taco1.getPrice(), 0.001);

    }

}