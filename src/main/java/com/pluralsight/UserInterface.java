package com.pluralsight;

import java.util.*;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);

    private Order activeOrder;

    public void displayHomeScreen() {

        boolean running = true;
        while (running) {
            System.out.println("Tacolicious" +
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
            System.out.println("Order Menu\n" +
                    "1) Add Taco\n" +
                    "2) Add Drink\n" +
                    "3) Add Chips and Salsa\n" +
                    "4) Checkout\n" +
                    "0) Cancel Order");

            String option = this.scanner.nextLine();

            switch (option) {
                case "1" -> System.out.println("Placeholder");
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
        System.out.println("1) Small - $2.00\n" +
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

    }

