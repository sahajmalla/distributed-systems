package com.fulda.sahaj.demo.Products.DTO;

import com.fulda.sahaj.demo.Products.Models.Product;
import java.math.BigDecimal;

public class ProductDetailDTO {
    private final Long id;
    private final String name;
    private final BigDecimal price;
    private final String size;
    private final String color;
    private final Integer stock;
    private final boolean soldOut;

    public ProductDetailDTO(Long id, String name, BigDecimal price, String size, String color, Integer stock, boolean soldOut) {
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

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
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

