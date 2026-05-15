package com.pluralsight;

public class Product {
// add variables
    private int id;

    private String name;

    private float price;
    //make constructor

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    //add getters and setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getPrice() {
        return price;
    }




//    public Product(int id, String name, float price) {
    }

