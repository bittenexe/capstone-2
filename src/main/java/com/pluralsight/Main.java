package com.pluralsight;

public class Main {
    public static void main(String[] args) {

        // Testing Drinks
        DrinkChoice firstDrink = new DrinkChoice("Coke ", (DrinkSize.SMALL));
        System.out.println(firstDrink.getName());
        System.out.printf("%.2f", firstDrink.getPrice());
        System.out.println();
        System.out.println();

        DrinkChoice secondDrink = new DrinkChoice("Dr.Pepper ", (DrinkSize.MEDIUM));
        System.out.println(secondDrink.getName());
        System.out.printf("%.2f", secondDrink.getPrice());
        System.out.println();
        System.out.println();

        DrinkChoice thirdDrink = new DrinkChoice("Pepsi ", (DrinkSize.LARGE));
        System.out.println(thirdDrink.getName());
        System.out.printf("%.2f", thirdDrink.getPrice());
        System.out.println();
        System.out.println();

        //Testing Chips
        ChipsAndSalsa firstChips = new ChipsAndSalsa();
        System.out.println(firstChips.getName());
        System.out.printf("%.2f", firstChips.getPrice());
        System.out.println();
        System.out.println();

        //Testing com.pluralsight.Toppings
        RegularToppings toppings1 = new RegularToppings("Lettuce");
        System.out.println(toppings1.getName());
        System.out.printf("%.2f", toppings1.getPrice());
        System.out.println();
        System.out.println();


        //Testing Sauces
        Sauce sauce1 = new Sauce(SalsaType.SALSA_VERDE);
        System.out.println(sauce1.getName());
        System.out.printf("%.2f", sauce1.getPrice());
        System.out.println();
        System.out.println();

        Sauce sauce2 = new Sauce((SalsaType.EXTRA_HOT));
        System.out.println(sauce2.getName());
        System.out.printf("%.2f", sauce2.getPrice());
        System.out.println();
        System.out.println();

        //Testing Sides
        Sides side1 = new Sides("Crema");
        System.out.println(side1.getName());
        System.out.printf("%.2f", side1.getPrice());
        System.out.println();
        System.out.println();

        //Testing Meat
        Meat meat1 = new Meat("Al Pastor", false, TacoType.BURRITO);
        System.out.println(meat1.getName());
        System.out.printf("%.2f", meat1.getPrice());
        System.out.println();
        System.out.println();

        //Testing Cheese
        Cheese cheese1 = new Cheese("Queso Fresco", false, TacoType.SINGLE);
        System.out.println(cheese1.getName());
        System.out.printf("%.2f", cheese1.getPrice());
        System.out.println();
        System.out.println();

    }
}
