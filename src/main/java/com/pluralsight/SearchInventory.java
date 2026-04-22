package com.pluralsight;
import java.util.ArrayList;
import java.util.Scanner;

public class SearchInventory {
    public static void main(String[] args) {
        ArrayList<Product> inventory = new ArrayList<>();

        System.out.println( "We carry the following inventory: ");

        for (int i = 0; i < inventory.size(); i++) {
            Product p = inventory.get(i);

            System.out.println(p.getName());
        }

        inventory.add(new Product(1,"Aura", 28.95F) );
        inventory.add( new Product(2,"Vibes", 54.95F));
        inventory.add (new Product(3,"Rizz", 89.99F));
        inventory.add( new Product(4,"Rhythm", 109.85F));
        inventory.add(new Product(5,"Talent", 299.99F));

        for (int i = 0; i < inventory.size(); i++){
            Product p = inventory.get(i);
            System.out.println(p.getName() + "$" + p.getPrice());
        }










        }//End of PSVM


    } // End of public class
