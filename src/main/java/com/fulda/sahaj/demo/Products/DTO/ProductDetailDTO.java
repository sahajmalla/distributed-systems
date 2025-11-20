package com.fulda.sahaj.demo.Products.DTO;

import com.fulda.sahaj.demo.Products.Models.Product;

public class ProductDetailDTO {
    private final Integer id;
    private final String name;
    private final float price;
    private final String size;
    private final String color;
    private final Integer stock;
    private final boolean soldOut;

    public ProductDetailDTO(Integer id, String name, float price, String size, String color, Integer stock, boolean soldOut) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.size = size;
        this.color = color;
        this.stock = stock;
        this.soldOut = soldOut;
    }

    public static ProductDetailDTO from(Product product, int stock) {
        boolean soldOut = stock <= 0;
        return new ProductDetailDTO(
            product.getId(),
            product.getName(),
            product.getPrice(),
            product.getSize(),
            product.getColor(),
            stock,
            soldOut
        );
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getPrice() {
        return price;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public Integer getStock() {
        return stock;
    }

    public boolean isSoldOut() {
        return soldOut;
    }
}

