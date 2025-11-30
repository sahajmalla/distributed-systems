package com.fulda.sahaj.demo.Products.Models;

import jakarta.persistence.*;

@Entity
@NamedQueries({
    @NamedQuery(name = "Product.findByColor", query = "SELECT p FROM Product p WHERE p.color = :color"),
    @NamedQuery(name = "Product.findAllBlack", query = "SELECT p FROM Product p WHERE p.color = 'black'"),
    @NamedQuery(name = "Product.findAllRed", query = "SELECT p FROM Product p WHERE p.color = 'red'"),
    @NamedQuery(name = "Product.findAllBlue", query = "SELECT p FROM Product p WHERE p.color = 'blue'"),
    @NamedQuery(name = "Product.findAllGreen", query = "SELECT p FROM Product p WHERE p.color = 'green'"),
    @NamedQuery(name = "Product.findAllPink", query = "SELECT p FROM Product p WHERE p.color = 'pink'"),
    @NamedQuery(name = "Product.findAllWhite", query = "SELECT p FROM Product p WHERE p.color = 'white'"),
    @NamedQuery(name = "Product.findAllSilver", query = "SELECT p FROM Product p WHERE p.color = 'silver'"),
    @NamedQuery(name = "Product.findAllBrown", query = "SELECT p FROM Product p WHERE p.color = 'brown'")
})
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private float price;
    private String size;
    private String color;

    public Product() {
        // Default constructor for JSON deserialization
    }

    public Product(Long id, String name, double price, String size, String color) {
        this.id = id;
        this.name = name;
        this.price = (float) price;
        this.size = size;
        this.color = color;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
