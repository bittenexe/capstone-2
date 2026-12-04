package com.pluralsight;

import com.pluralsight.enums.Entree;
import com.pluralsight.enums.Shell;
import com.pluralsight.ordering.Taco;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TacoTest {

    // Testing TacoType pricing
   @Test
    public void testSingleTacoPrice() {
       Taco taco1 = new Taco(Entree.SINGLE, Shell.CORN);
       assertEquals(3.50, taco1.getPrice(), 0.001);
   }

    @Test
    public void testPlateTacoPrice() {
        Taco taco1 = new Taco(Entree.PLATE, Shell.FLOUR);
        assertEquals(5.00, taco1.getPrice(), 0.001);
    }

    @Test
    public void testBurritoPrice () {
       Taco taco1 = new Taco(Entree.BURRITO, Shell.BOWL);
       assertEquals(8.50,taco1.getPrice(), 0.001 );
    }

    // Creating taco objects and calling addTopping() to pass Meat and Cheese objects as arguments
    @ Test
    public void testTacoWithToppings() {
       Taco taco1 = new Taco(Entree.SINGLE, Shell.CORN);
       Meat meat1 = new Meat("Carne Asada", false, Entree.SINGLE);
       Cheese cheese1 = new Cheese("Queso Fresco", false, Entree.SINGLE);

       taco1.addTopping(meat1);
       taco1.addTopping(cheese1);

       assertEquals(5.25, taco1.getPrice(), 0.001);

    }

}