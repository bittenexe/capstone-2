package com.pluralsight;

import java.util.*;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);

    private Order activeOrder;

    public void displayHomeScreen() {

        boolean running = true;
        while (running) {
            System.out.println(
                    "Tacolicious" +
                    "\n 1) Place an Order" +
                    "\n 0) Exit");

            String option = this.scanner.nextLine();
            switch (option) {
                case "1" -> this.displayOrderScreen();
                case "0" -> running = false;
                default -> System.out.println("Invalid selection.");

            }

        }
    }

    public void displayOrderScreen() {
        this.activeOrder = new Order();
        boolean ordering = true;
        while (ordering) {
            System.out.println(
                    "Order Menu\n" +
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
                case "4" -> System.out.println("Placeholder");
                case "0" -> ordering = false;
                default -> System.out.println("Invalid selection.");

            }
        }
    }

    public void addDrink() {
        ArrayList<String> beverages = new ArrayList<>();
        beverages.add("Coke");
        beverages.add("Dr.Pepper");
        beverages.add("Sierra Mist");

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
        System.out.println(
                "1) Small - $2.00\n" +
                "2) Medium - $2.50\n" +
                "3) Large - $3.00");

        String sizeOption = this.scanner.nextLine();
        Size selectedSize = null;
        switch (sizeOption) {

            case "1" -> selectedSize = (Size.SMALL);
            case "2" -> selectedSize = (Size.MEDIUM);
            case "3" -> selectedSize = (Size.LARGE);
            default -> System.out.println("Invalid selection.");
        }

        if (selectedSize == null) {
            return;
        }

        DrinkChoice drink = new DrinkChoice(selectedDrink, selectedSize);
        this.activeOrder.addItems(drink);
    }

    public void addChipsAndSalsa() {
        ChipsAndSalsa salsa = new ChipsAndSalsa();
        this.activeOrder.addItems(salsa);
        System.out.printf("%.2f", this.activeOrder.getTotal());

    }

    public void addTacos() {
        System.out.println(
                "1) Single Taco - $3.50\n" +
                "2) Taco Plate (3) - $5.00\n" +
                "3) Burrito - $8.50");

        String tacoOption = this.scanner.nextLine();
        Entree selectedTaco = null;

        switch(tacoOption) {

            case "1" -> selectedTaco = Entree.SINGLE;
            case "2" -> selectedTaco = Entree.PLATE;
            case "3" -> selectedTaco = Entree.BURRITO;
            default -> System.out.println("Invalid selection.");
        }

        if (selectedTaco == null) {
            return;
        }

        System.out.println(
                "1) Corn Shell\n" +
                "2) Flour Shell\n" +
                "3) Hard Shell\n" +
                "4) Bowl");

        String shellOption = this.scanner.nextLine();
        Shell selectedShell = null;

        switch(shellOption) {

            case "1" -> selectedShell = Shell.CORN;
            case "2" -> selectedShell = Shell.FLOUR;
            case "3" -> selectedShell = Shell.HARD;
            case "4" -> selectedShell = Shell.BOWL;
            default -> System.out.println("Invalid selection.");
        }

        if (selectedShell == null) {
            return;
        }

        ArrayList<String> meats = new ArrayList<>();
        meats.add("Carne Asada");
        meats.add("Al Pastor");
        meats.add("Carnitas");
        meats.add("Pollo");
        meats.add("Chorizo");
        meats.add("Pescado");

        int number = 1;

        for (String meat : meats) {
            System.out.println(number + ") " + meat);

            number += 1;
        }

        String meatOption = this.scanner.nextLine();
        String selectedMeat = null;

        switch (meatOption) {

            case "1" -> selectedMeat = meats.get(0);
            case "2" -> selectedMeat  = meats.get(1);
            case "3" -> selectedMeat = meats.get(2);
            case "4" -> selectedMeat = meats.get(3);
            case "5" -> selectedMeat = meats.get(4);
            case "6" -> selectedMeat = meats.get(5);
            default -> System.out.println("Invalid selection.");
        }

        if (selectedMeat == null) {
            return;
        }

        System.out.println("Would you like extra meat? Y/N: ");
        String extraOption = this.scanner.nextLine();
        boolean extraMeat = false;

        if (extraOption.equals("Y")) {
            extraMeat = true;
        } else if (extraOption.equals("N")) {
            extraMeat = false;
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        Taco taco = new Taco(selectedTaco, selectedShell);
        Meat meat = new Meat(selectedMeat, extraMeat, selectedTaco);
        taco.addTopping(meat);
        this.activeOrder.addItems(taco);
        System.out.printf("%.2f", this.activeOrder.getTotal());
        }

    }


