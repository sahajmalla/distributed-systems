package com.fulda.sahaj.demo.Models;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private int id;
    private String name;
    private float price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = (float) price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
