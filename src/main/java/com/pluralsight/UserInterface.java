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
                case "0" -> ordering = false;
                default -> System.out.println("Invalid selection.");

            }
        }
    }
}
