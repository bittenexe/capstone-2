package com.pluralsight;

import com.pluralsight.enums.Entree;
import com.pluralsight.enums.Shell;
import com.pluralsight.enums.Size;
import com.pluralsight.ordering.DrinkChoice;
import com.pluralsight.ordering.Order;
import com.pluralsight.ordering.Taco;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    // Testing an Order object with an empty ArrayList<>
    @Test
    void testEmptyOrderTotal() {
        Order order = new Order();
        assertEquals(0.0, order.getTotal() , .001);
    }

    // Testing addItems() to add DrinkChoice into the ArrayList<Items>
    @Test
    void testSingleDrinkOrderTotal () {
        Order order1 = new Order();
        DrinkChoice drink1 = new DrinkChoice("Coke", Size.LARGE);

        order1.addItems(drink1);

        assertEquals(3.00, order1.getTotal(), .001);
    }

    // Testing addItems() to add DrinkChoice and Taco into the ArrayList<Items>
    @Test
    void testDoubleOrderTotal () {
        Order order2 = new Order();
        DrinkChoice drink2 = new DrinkChoice("Lemonade", Size.SMALL);
        Taco taco = new Taco(Entree.SINGLE, Shell.CORN);

        order2.addItems(drink2);
        order2.addItems(taco);

        assertEquals(5.50, order2.getTotal(), .001);
    }
}