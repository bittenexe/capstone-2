package com.pluralsight.ui;

import com.pluralsight.enums.Entree;
import com.pluralsight.enums.Salsa;
import com.pluralsight.enums.Shell;
import com.pluralsight.enums.Size;
import com.pluralsight.ordering.ChipsAndSalsa;
import com.pluralsight.ordering.DrinkChoice;
import com.pluralsight.ordering.Order;
import com.pluralsight.ordering.Taco;
import com.pluralsight.toppings.*;

import java.util.*;

public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);
    private Order activeOrder;

    //region Home Screen
    public void displayHomeScreen() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== TACO BELLA-LUGOSI =====");
            System.out.println("1) Place an Order\n0) Exit");

            String option = this.getChoice();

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
            System.out.println("\n===== CURRENT ORDER =====");
            this.displayOrder();

            System.out.println("\n===== THE FEEDING MENU =====\n" +
                    "1) Add Tacomb\n" +
                    "2) Add Elixir\n" +
                    "3) Add Crypts and Salsa\n" +
                    "4) Sink Your Teeth In\n" +
                    "0) Cancel Order");

            String option = this.getChoice();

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

    //region Menu Methods
    private String getChoice() {
        System.out.print("Choose an option: ");
        return this.scanner.nextLine().trim().toUpperCase();
    }

    // Displays any menu made of Strings.
    private void displayOptions(ArrayList<String> options) {
        int number = 1;
        for (String option : options) {
            System.out.println(number + ") " + option);
            number += 1;
        }
    }

    // Returns a valid menu number. Zero means Back or Done.
    private int selectNumber(int numberOfOptions) {
        while (true) {
            String choice = this.getChoice();

            for (int number = 0; number <= numberOfOptions; number++) {
                if (choice.equals("" + number)) {
                    return number;
                }
            }

            System.out.println("Invalid selection. Try again.");
        }
    }

    private boolean askYesNo(String question) {
        while (true) {
            System.out.println(question + " Y/N:");
            String choice = this.getChoice();

            if (choice.equals("Y")) {
                return true;
            } else if (choice.equals("N")) {
                return false;
            }

            System.out.println("Invalid selection. Try Y or N.");
        }
    }

    private ArrayList<Salsa> getSalsas() {
        ArrayList<Salsa> sauces = new ArrayList<>();
        sauces.add(Salsa.SALSA_VERDE);
        sauces.add(Salsa.SALSA_ROJA);
        sauces.add(Salsa.PICO_DE_GALLO);
        sauces.add(Salsa.HABANERO);
        sauces.add(Salsa.CHIPOTLE);

        return sauces;
    }

    private void displaySalsas(ArrayList<Salsa> sauces) {
        int number = 1;

        for (Salsa sauce : sauces) {
            System.out.println(number + ") " + sauce.getName());
            number += 1;
        }
    }
    //endregion

    //region 1 - Add Taco
    public void addTacos() {

        //region Entrée Selection
        System.out.println("\nSelect your entree:\n" +
                "1) Single Tacomb - $3.50\n" +
                "2) 3 Blood Platelet - $5.00\n" +
                "3) Burried-to - $8.50\n" +
                "0) Back");

        int option = this.selectNumber(3);
        Entree selectedTaco = null;

        switch (option) {
            case 1 -> selectedTaco = Entree.SINGLE;
            case 2 -> selectedTaco = Entree.PLATE;
            case 3 -> selectedTaco = Entree.BURRITO;
            case 0 -> { return; }
        }
        //endregion

        //region Shell Selection
        Shell selectedShell = null;

        if (selectedTaco == Entree.BURRITO) {
            selectedShell = Shell.FLOUR;
            System.out.println("\nAll Burried-tos are laid to rest in a flour tortilla.");
        } else {    System.out.println("\nSelect your shell:\n" +
                "1) Corn Shell\n" +
                "2) Flour Shell\n" +
                "3) Hard Shell\n" +
                "4) Bowl\n" +
                "0) Back");

            option = this.selectNumber(4);

            switch (option) {
                case 1 -> selectedShell = Shell.CORN;
                case 2 -> selectedShell = Shell.FLOUR;
                case 3 -> selectedShell = Shell.HARD;
                case 4 -> selectedShell = Shell.BOWL;
                case 0 -> { return; }
            }

        }

        Taco taco = new Taco(selectedTaco, selectedShell);
        //endregion

        //region Meat Selection
        ArrayList<String> meats = new ArrayList<>();
        meats.add("Carne Asada");
        meats.add("Al Pastor");
        meats.add("Carnitas");
        meats.add("Pollo");
        meats.add("Chorizo");
        meats.add("Pescado");

        System.out.println("\nSelect your meat:");
        this.displayOptions(meats);
        System.out.println("0) Cancel entree");

        option = this.selectNumber(meats.size());

        if (option == 0) {
            return;
        }

        String selectedMeat = meats.get(option - 1);
        boolean extraMeat = this.askYesNo("\nWould you like extra meat?");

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
        this.displayOptions(cheeses);
        System.out.println("0) Cancel entree");

        option = this.selectNumber(cheeses.size());

        if (option == 0) {
            return;
        }

        String selectedCheese = cheeses.get(option - 1);
        boolean extraCheese = this.askYesNo("\nWould you like extra cheese?");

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
            this.displayOptions(regularToppings);
            System.out.println("0) Done");

            option = this.selectNumber(regularToppings.size());

            if (option != 0) {
                RegularToppings topping = new RegularToppings(regularToppings.get(option - 1));
                taco.addTopping(topping);
            } else {
                choosingToppings = false;
            }

        }
        //endregion

        //region Sauce Selection
        ArrayList<Salsa> sauces = this.getSalsas();

        boolean choosingSauces = true;


        while (choosingSauces) {
            System.out.println("\nSelect your sauces:");
            this.displaySalsas(sauces);
            System.out.println("0) Done");

            option = this.selectNumber(sauces.size());

            if (option != 0) {
                Sauce sauce = new Sauce(sauces.get(option - 1));
                taco.addTopping(sauce);


            } else {
                (choosingSauces) = false;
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
            this.displayOptions(sides);
            System.out.println("0) Done");

            option = this.selectNumber(sides.size());

            if (option != 0) {
                Sides side = new Sides(sides.get(option - 1));
                taco.addTopping(side);
            } else {
                (choosingSides) = false;

            }
        }
        //endregion

        //region Salsa and Queso
        boolean covered = this.askYesNo("\nWould you like your entree covered in salsa and queso?");

        //endregion

        this.activeOrder.addItems(taco);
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
        this.displayOptions(beverages);
        System.out.println("0) Back");

        int option = this.selectNumber(beverages.size());

        if (option == 0) {
            return;
        }

        String selectedDrink = beverages.get(option - 1);
        //endregion

        //region Drink Size Selection
        System.out.println("\nSelect your drink size:\n" +
                "1) Small - $2.00\n" +
                "2) Medium - $2.50\n" +
                "3) Large - $3.00\n" +
                "0) Back");

        option = this.selectNumber(3);
        Size selectedSize = null;

        switch (option) {
            case 1 -> selectedSize = Size.SMALL;
            case 2 -> selectedSize = Size.MEDIUM;
            case 3 -> selectedSize = Size.LARGE;
            case 0 -> { return; }
        }
        //endregion

        DrinkChoice drink = new DrinkChoice(selectedDrink, selectedSize);
        this.activeOrder.addItems(drink);
    }
    //endregion

    //region 3 - Add Chips and Salsa
    public void addChipsAndSalsa() {
        ArrayList<Salsa> chips = this.getSalsas();

        System.out.println("\nSelect your salsa:");
        this.displaySalsas(chips);
        System.out.println("0) Back");

        int option = this.selectNumber(chips.size());

        if (option == 0) {
            return;
        }

        Salsa selectedSalsa = chips.get(option - 1);
        ChipsAndSalsa chipsAndSalsa = new ChipsAndSalsa(selectedSalsa);

        this.activeOrder.addItems(chipsAndSalsa);
    }
    //endregion

    //region Order Summary
    public void displayOrder() {
        System.out.print(this.activeOrder.getSummary());
    }
    //endregion

    //region 4 - Checkout
    public boolean checkout() {

        if (this.activeOrder.isEmpty()) {
            System.out.println("\nYou must add an item before checking out.");
            return false;
        }

        System.out.println("\n===== CHECKOUT =====");
        this.displayOrder();

        System.out.println("1) Confirm order\n0) Cancel order");

        int option = this.selectNumber(1);

        if (option == 0) {
            System.out.println("Order cancelled.");
            return true;
        }

        if (this.activeOrder.saveReceipt()) {
            System.out.println("\nOrder confirmed.");
            return true;
        }

        return false;
    }
    //endregion
}