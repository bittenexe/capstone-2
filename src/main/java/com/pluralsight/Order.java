package com.pluralsight;

import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class Order {

    private ArrayList<Items> items = new ArrayList<>();

    public void addItems(Items item) {
        this.items.add(item);
    }

    //region Getters and this.isEmpty()
    public double getTotal() {
        double total = 0;

        for (Items i : this.items) {
            total += i.getPrice();
        }

        return total;
    }

    public ArrayList<Items> getItems() {
        return this.items;
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }
    //endregion

    //region saveReceipt()
    public boolean saveReceipt() {
        LocalDateTime today = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = today.format(formatter) + ".txt";

        try {
            FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter writer = new BufferedWriter(fileWriter);

            writer.write("Taco Bella-Lugosi's\n");

            for (Items i : this.items) {
                writer.write(i.getName());
                writer.write(" - $");
                writer.write(String.format("%.2f", i.getPrice()));
                writer.write("\n");
            }

            writer.write("Total: $");
            writer.write(String.format("%.2f", this.getTotal()));

            writer.close();

        } catch (IOException e) {
            System.out.println("Receipt not saved.");
            return false;
        }
        return true;
    }
    //endregion

    //region getSummary()
    public String getSummary() {
        if (this.isEmpty()) {
            return "Your order is empty.\n";
        }

        String summary = "";

        for (Items item : this.items) {
            summary += String.format("%s - $%.2f%n",
                    item.getName(), item.getPrice());
            summary += item.getDetails();
        }

        summary += String.format("%nOrder total: $%.2f%n",
                this.getTotal());
        summary += "==============================\n";

        return summary;
    }
    //endregion
}

