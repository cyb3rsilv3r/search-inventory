package com.pluralsight;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class SearchInventory {
    public static void main(String[] args) {
        ArrayList<Product> inventory = new ArrayList<>();
//Add array list
        Scanner scanner = new Scanner(System.in);
// add scanner
        System.out.println("Enter product name:");
        String searchName = scanner.nextLine().trim();

// add. trim to account for user errors
        inventory.add(new Product(1, "Aura", 28.95F));
        inventory.add(new Product(2, "Vibes", 54.95F));
        inventory.add(new Product(3, "Rizz", 89.99F));
        inventory.add(new Product(4, "Rhythm", 109.85F));
        inventory.add(new Product(5, "Talent", 299.99F));

        try (FileWriter writer = new FileWriter("inventory.csv",true )) {

            for (Product p : inventory) {
                if (p.getName().equalsIgnoreCase(searchName)) {
                    System.out.println("Item Found: " + p.getId() + " " + p.getName() + " $" + p.getPrice());

                    writer.write(p.getId() + "|" + p.getName() + "|" + p.getPrice() + "\n");
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}