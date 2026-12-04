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

        //region ASCII Main Menu

        // Keeps the home screen running until the user chooses to exit.
        while (running) {
            System.out.print("""

         /\\                 /\\
        (  '._   (•.•)   _.'  )
         `-._ `--/ V \\--' _.-'
             `---"---"---'

     T A C O  B E L L A - L U G O S I'S
     ─────────────── ♱ ───────────────
               Rest in queso.

            1) Invoke an Order
            0) Banish & Exit

     ─────────────── ♱ ───────────────
    """);


            String option = this.getChoice();

            switch (option) {
                case "1" -> this.displayOrderScreen();
                case "0" -> running = false;
                default -> System.out.println("Oops, a grave mistake. Try again.");
            }
        }
    }
    //endregion

    //region Order Screen
    public void displayOrderScreen() {

        // Has-A relationship: the UI holds an Order object.
        // A new Order is created each time this screen is opened.
        this.activeOrder = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.print("""

─────────────── ♱ ───────────────
          CURRENT ORDER
─────────────── ♱ ───────────────
""");

            this.displayOrder();

            System.out.print("""

    ─────────────── ♱ ───────────────
            THE FEEDING MENU
    ─────────────── ♱ ───────────────

    1) Add Tacomb
    2) Add Elixir
    3) Add Crypts and Salsa
    4) Sink Your Teeth In
    0) Banish the Order

    ─────────────── ♱ ───────────────
    """);

            String option = this.getChoice();

            switch (option) {
                case "1" -> this.addTacos();
                case "2" -> this.addDrink();
                case "3" -> this.addChipsAndSalsa();

                // Checkout returns true when the order is finished.
                // ! reverses true to false, ending the ordering loop.
                case "4" -> ordering = !this.checkout();

                case "0" -> ordering = false;
                default -> System.out.println("Oops, a grave mistake. Try again.");
            }
        }

        // Clears the reference to the previous order.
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

        // For-each loop: used when I need to visit every item
        // in a collection without accessing its index.
        for (String option : options) {
            System.out.println(number + ") " + option);
            number += 1;
        }
    }

    // Returns a valid menu number. Zero means Back or Done.
    private int selectNumber(int numberOfOptions) {

        // While loop: I don't know how many attempts the user will need.
        while (true) {
            String choice = this.getChoice();

            // For loop: checks the input against a known range of numbers.
            // Returning a valid number exits the entire method.
            for (int number = 0; number <= numberOfOptions; number++) {
                if (choice.equals("" + number)) {
                    return number;
                }
            }

            System.out.println("Invalid selection. Try again.");
        }
    }

    // Abstraction: yes/no validation is handled in one reusable method.
    // Other methods can ask different questions without repeating this logic.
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

    // Reuses the same salsa choices for both Sauce and ChipsAndSalsa.
    private ArrayList<Salsa> getSalsas() {
        ArrayList<Salsa> sauces = new ArrayList<>();
        sauces.add(Salsa.SALSA_VERDE);
        sauces.add(Salsa.SALSA_ROJA);
        sauces.add(Salsa.CHIPOTLE);
        sauces.add(Salsa.HABANERO);
        sauces.add(Salsa.EXTRA_HOT);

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

        // The constructor receives the selected enums to build a Taco.
        // The remaining selections will customize this same object.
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

        // Menu numbers start at 1, but ArrayList indexes start at 0.
        String selectedMeat = meats.get(option - 1);
        boolean extraMeat = this.askYesNo("Would you like extra meat?");

        // Inheritance: Meat inherits shared fields and behavior
        // from PremiumToppings and Toppings.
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
        boolean extraCheese = this.askYesNo("Would you like extra cheese?");

        Cheese cheese = new Cheese(selectedCheese, extraCheese, selectedTaco);

        // Polymorphism: addTopping() accepts Toppings as a parameter,
        // allowing different child classes to be added to the same ArrayList.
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

        // While loop: the number of toppings is determined by the customer.
        // Selecting 0 changes the boolean to false and ends the loop.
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
        boolean covered = this.askYesNo("Would you like your entree covered in salsa and queso?");

        // Encapsulation: uses a setter to update the Taco's private field
        // instead of accessing the field directly from the UI.
        taco.setCovered(covered);

        //endregion

        // Polymorphism: Order accepts anything that implements Items.
        // Taco, DrinkChoice and ChipsAndSalsa share this interface.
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

        // Abstraction: Order handles building the summary.
        // The UI only retrieves and displays the returned String.
        System.out.print(this.activeOrder.getSummary());
    }
    //endregion

    //region 4 - Checkout
    public boolean checkout() {

        if (this.activeOrder.isEmpty()) {
            System.out.println("\nYou must add an item before checking out.");
            return false;
        }

        System.out.print("""

        ─────────────── ♱ ───────────────
                    CHECKOUT
        ─────────────── ♱ ───────────────
        """);
        this.displayOrder();

        System.out.println("1) Confirm order\n0) Cancel order");

        int option = this.selectNumber(1);

        if (option == 0) {
            System.out.println("Order cancelled.");
            return true;
        }

        // Separation of responsibilities: Order handles file writing,
        // while the UI handles customer interaction.
        // Only exits checkout successfully if the receipt is saved.
        if (this.activeOrder.saveReceipt()) {
            System.out.println("\nOrder confirmed.");
            return true;
        }

        return false;
    }
    //endregion
}