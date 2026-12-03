package com.pluralsight;

import java.util.*;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order activeOrder;

    //region Home Screen
    public void displayHomeScreen() {

        boolean running = true;

        while (running) {
            System.out.println(
                    "Tacolicious\n" +
                            "1) Place an Order\n" +
                            "0) Exit");

            String option = this.scanner.nextLine();

            switch (option) {
                case "1" -> this.displayOrderScreen();
                case "0" -> running = false;
                default -> System.out.println("Invalid selection.");
            }
        }
    }
    //endregion

    //region Order Screen
    public void displayOrderScreen() {

        this.activeOrder = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.println(
                    "\nOrder Menu\n" +
                            "1) Add Taco\n" +
                            "2) Add Drink\n" +
                            "3) Add Chips and Salsa\n" +
                            "4) Checkout\n" +
                            "0) Cancel Order");

            String option = this.scanner.nextLine();

            switch (option) {
                case "1" -> this.addTacos();
                case "2" -> this.addDrink();
                case "3" -> this.addChipsAndSalsa();
                case "4" -> ordering = !this.checkout();
                case "0" -> ordering = false;
                default -> System.out.println("Invalid selection.");
            }
        }

        this.activeOrder = null;
    }
    //endregion

    //region 1 - Add Taco
    public void addTacos() {

        //region Entrée Selection
        System.out.println(
                "\nSelect your entree:\n" +
                        "1) Single Taco - $3.50\n" +
                        "2) Taco Plate (3) - $5.00\n" +
                        "3) Burrito - $8.50");

        String tacoOption = this.scanner.nextLine();
        Entree selectedTaco = null;

        switch (tacoOption) {
            case "1" -> selectedTaco = Entree.SINGLE;
            case "2" -> selectedTaco = Entree.PLATE;
            case "3" -> selectedTaco = Entree.BURRITO;
            default -> System.out.println("Invalid selection.");
        }

        if (selectedTaco == null) {
            return;
        }
        //endregion

        //region Shell Selection
        System.out.println(
                "\nSelect your shell:\n" +
                        "1) Corn Shell\n" +
                        "2) Flour Shell\n" +
                        "3) Hard Shell\n" +
                        "4) Bowl");

        String shellOption = this.scanner.nextLine();
        Shell selectedShell = null;

        switch (shellOption) {
            case "1" -> selectedShell = Shell.CORN;
            case "2" -> selectedShell = Shell.FLOUR;
            case "3" -> selectedShell = Shell.HARD;
            case "4" -> selectedShell = Shell.BOWL;
            default -> System.out.println("Invalid selection.");
        }

        if (selectedShell == null) {
            return;
        }
        //endregion

        Taco taco = new Taco(selectedTaco, selectedShell);

        //region Meat Selection
        ArrayList<String> meats = new ArrayList<>();
        meats.add("Carne Asada");
        meats.add("Al Pastor");
        meats.add("Carnitas");
        meats.add("Pollo");
        meats.add("Chorizo");
        meats.add("Pescado");

        System.out.println("\nSelect your meat:");

        int number = 1;

        for (String meat : meats) {
            System.out.println(number + ") " + meat);
            number += 1;
        }

        String meatOption = this.scanner.nextLine();
        String selectedMeat = null;

        switch (meatOption) {
            case "1" -> selectedMeat = meats.get(0);
            case "2" -> selectedMeat = meats.get(1);
            case "3" -> selectedMeat = meats.get(2);
            case "4" -> selectedMeat = meats.get(3);
            case "5" -> selectedMeat = meats.get(4);
            case "6" -> selectedMeat = meats.get(5);
            default -> System.out.println("Invalid selection.");
        }

        if (selectedMeat == null) {
            return;
        }

        System.out.println("Would you like extra meat? Y/N:");

        String extraOption = this.scanner.nextLine().trim().toUpperCase();
        boolean extraMeat = false;

        if (extraOption.equals("Y")) {
            extraMeat = true;
        } else if (extraOption.equals("N")) {
            extraMeat = false;
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        Meat meat = new Meat(selectedMeat, extraMeat, selectedTaco);
        taco.addTopping(meat);
        //endregion

        //region Cheese Selection
        ArrayList<String> cheeses = new ArrayList<>();
        cheeses.add("Queso Fresco");
        cheeses.add("Oaxaca");
        cheeses.add("Cotija");
        cheeses.add("Cheddar");

        System.out.println("\nSelect your cheese:");

        number = 1;

        for (String cheese : cheeses) {
            System.out.println(number + ") " + cheese);
            number += 1;
        }

        String cheeseOption = this.scanner.nextLine();
        String selectedCheese = null;

        switch (cheeseOption) {
            case "1" -> selectedCheese = cheeses.get(0);
            case "2" -> selectedCheese = cheeses.get(1);
            case "3" -> selectedCheese = cheeses.get(2);
            case "4" -> selectedCheese = cheeses.get(3);
            default -> System.out.println("Invalid selection.");
        }

        if (selectedCheese == null) {
            return;
        }

        System.out.println("Would you like extra cheese? Y/N:");

        extraOption = this.scanner.nextLine().trim().toUpperCase();
        boolean extraCheese = false;

        if (extraOption.equals("Y")) {
            extraCheese = true;
        } else if (extraOption.equals("N")) {
            extraCheese = false;
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        Cheese cheese = new Cheese(selectedCheese, extraCheese, selectedTaco);
        taco.addTopping(cheese);
        //endregion

        //region Regular Toppings Selection
        ArrayList<String> regularToppings = new ArrayList<>();
        regularToppings.add("Lettuce");
        regularToppings.add("Cilantro");
        regularToppings.add("Onions");
        regularToppings.add("Tomatoes");
        regularToppings.add("Jalapeños");
        regularToppings.add("Radishes");
        regularToppings.add("Pico de Gallo");
        regularToppings.add("Guacamole");
        regularToppings.add("Corn");

        boolean choosingToppings = true;
        boolean hasTopping = false;

        while (choosingToppings) {

            System.out.println("\nSelect your regular toppings:");

            number = 1;

            for (String topping : regularToppings) {
                System.out.println(number + ") " + topping);
                number += 1;
            }

            System.out.println("0) Done");

            String toppingOption = this.scanner.nextLine();
            String selectedTopping = null;

            switch (toppingOption) {
                case "1" -> selectedTopping = regularToppings.get(0);
                case "2" -> selectedTopping = regularToppings.get(1);
                case "3" -> selectedTopping = regularToppings.get(2);
                case "4" -> selectedTopping = regularToppings.get(3);
                case "5" -> selectedTopping = regularToppings.get(4);
                case "6" -> selectedTopping = regularToppings.get(5);
                case "7" -> selectedTopping = regularToppings.get(6);
                case "8" -> selectedTopping = regularToppings.get(7);
                case "9" -> selectedTopping = regularToppings.get(8);
                case "0" -> choosingToppings = false;
                default -> System.out.println("Invalid selection.");
            }

            if (selectedTopping != null) {
                RegularToppings topping = new RegularToppings(selectedTopping);
                taco.addTopping(topping);
                hasTopping = true;
            }

            if (!choosingToppings && !hasTopping) {
                System.out.println("Please select at least one topping.");
                choosingToppings = true;
            }
        }
        //endregion

        //region Sauce Selection
        ArrayList<Salsa> sauces = new ArrayList<>();
        sauces.add(Salsa.SALSA_VERDE);
        sauces.add(Salsa.SALSA_ROJA);
        sauces.add(Salsa.CHIPOTLE);
        sauces.add(Salsa.HABANERO);
        sauces.add(Salsa.EXTRA_HOT);

        boolean choosingSauces = true;
        boolean hasSauce = false;

        while (choosingSauces) {

            System.out.println("\nSelect your sauces:");

            number = 1;

            for (Salsa sauce : sauces) {
                System.out.println(number + ") " + sauce.getName());
                number += 1;
            }

            System.out.println("0) Done");

            String sauceOption = this.scanner.nextLine();
            Salsa selectedSauce = null;

            switch (sauceOption) {
                case "1" -> selectedSauce = sauces.get(0);
                case "2" -> selectedSauce = sauces.get(1);
                case "3" -> selectedSauce = sauces.get(2);
                case "4" -> selectedSauce = sauces.get(3);
                case "5" -> selectedSauce = sauces.get(4);
                case "0" -> choosingSauces = false;
                default -> System.out.println("Invalid selection.");
            }

            if (selectedSauce != null) {
                Sauce sauce = new Sauce(selectedSauce);
                taco.addTopping(sauce);
                hasSauce = true;
            }

            if (!choosingSauces && !hasSauce) {
                System.out.println("Please select at least one sauce.");
                choosingSauces = true;
            }
        }
        //endregion

        //region Sides Selection
        ArrayList<String> sides = new ArrayList<>();
        sides.add("Lime Wedges");
        sides.add("Crema");

        boolean choosingSides = true;
        boolean hasSide = false;

        while (choosingSides) {

            System.out.println("\nSelect your sides:");

            number = 1;

            for (String side : sides) {
                System.out.println(number + ") " + side);
                number += 1;
            }

            System.out.println("0) Done");

            String sideOption = this.scanner.nextLine();
            String selectedSide = null;

            switch (sideOption) {
                case "1" -> selectedSide = sides.get(0);
                case "2" -> selectedSide = sides.get(1);
                case "0" -> choosingSides = false;
                default -> System.out.println("Invalid selection.");
            }

            if (selectedSide != null) {
                Sides side = new Sides(selectedSide);
                taco.addTopping(side);
                hasSide = true;
            }

            if (!choosingSides && !hasSide) {
                System.out.println("Please select at least one side.");
                choosingSides = true;
            }
        }
        //endregion

        //region Salsa and Queso Coverage
        System.out.println("Would you like your entree covered in salsa and queso? Y/N: ");

        String coveredOption = this.scanner.nextLine().trim().toUpperCase();

        if (coveredOption.equals("Y")) {
            taco.setCovered(true);
        } else if (coveredOption.equals("N")) {
            taco.setCovered(false);
        } else {
            System.out.println("Invalid selection");
            return;
        }
        //endregion

        this.activeOrder.addItems(taco);
        System.out.printf("Order total: $%.2f%n", this.activeOrder.getTotal());
    }
    //endregion

    //region 2 - Add Drink
    public void addDrink() {

        //region Drink Flavor Selection
        ArrayList<String> beverages = new ArrayList<>();
        beverages.add("Coke");
        beverages.add("Dr.Pepper");
        beverages.add("Sierra Mist");

        System.out.println("\nSelect your drink:");

        int number = 1;

        for (String drink : beverages) {
            System.out.println(number + ") " + drink);
            number += 1;
        }

        String selection = this.scanner.nextLine();
        String selectedDrink = "";

        switch (selection) {
            case "1" -> selectedDrink = beverages.get(0);
            case "2" -> selectedDrink = beverages.get(1);
            case "3" -> selectedDrink = beverages.get(2);
            default -> System.out.println("Invalid selection.");
        }

        if (selectedDrink.isEmpty()) {
            return;
        }
        //endregion

        //region Drink Size Selection
        System.out.println(
                "\nSelect your drink size:\n" +
                        "1) Small - $2.00\n" +
                        "2) Medium - $2.50\n" +
                        "3) Large - $3.00");

        String sizeOption = this.scanner.nextLine();
        Size selectedSize = null;

        switch (sizeOption) {
            case "1" -> selectedSize = Size.SMALL;
            case "2" -> selectedSize = Size.MEDIUM;
            case "3" -> selectedSize = Size.LARGE;
            default -> System.out.println("Invalid selection.");
        }

        if (selectedSize == null) {
            return;
        }
        //endregion

        DrinkChoice drink = new DrinkChoice(selectedDrink, selectedSize);
        this.activeOrder.addItems(drink);
    }
    //endregion

    //region 3 - Add Chips and Salsa
    public void addChipsAndSalsa() {

        ArrayList<Salsa> chips = new ArrayList<>();
        chips.add(Salsa.SALSA_VERDE);
        chips.add(Salsa.SALSA_ROJA);
        chips.add(Salsa.CHIPOTLE);
        chips.add(Salsa.HABANERO);
        chips.add(Salsa.EXTRA_HOT);

        System.out.println("\nSelect your salsa:");

        int number = 1;

        for (Salsa flavor : chips) {
            System.out.println(number + ") " + flavor.getName());
            number += 1;
        }

        String salsaOption = this.scanner.nextLine();
        Salsa selectedSalsa = null;

        switch (salsaOption) {
            case "1" -> selectedSalsa = chips.get(0);
            case "2" -> selectedSalsa = chips.get(1);
            case "3" -> selectedSalsa = chips.get(2);
            case "4" -> selectedSalsa = chips.get(3);
            case "5" -> selectedSalsa = chips.get(4);
            default -> System.out.println("Invalid selection.");
        }

        if (selectedSalsa == null) {
            return;
        }

        ChipsAndSalsa chipsAndSalsa = new ChipsAndSalsa(selectedSalsa);
        this.activeOrder.addItems(chipsAndSalsa);
        System.out.printf("%.2f%n", this.activeOrder.getTotal());
    }
    //endregion

    //region 4 - Checkout
    public boolean checkout() {

        if (this.activeOrder.isEmpty()) {
            System.out.println("Your order is empty.");
            return false;
        }

        System.out.println("\n===== CHECKOUT =====");

        for (Items item : this.activeOrder.getItems()) {
            System.out.printf("%s - $%.2f%n", item.getName(), item.getPrice());
        }

        System.out.printf("Order total: $%.2f%n", this.activeOrder.getTotal());

        System.out.println("1) Confirm order");
        System.out.println("0) Cancel order");

        String checkoutOption = this.scanner.nextLine();

        if (checkoutOption.equals("1")) {
            if (this.activeOrder.saveReceipt()) {
                System.out.println("Order confirmed.");
                return true;
            }
            return false;
        } else if (checkoutOption.equals("0")) {
            System.out.println("Order cancelled.");
            return true;
        } else {
            System.out.println("Invalid selection.");
            return false;
        }
    }
    //endregion
}