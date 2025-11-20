package com.fulda.sahaj.demo.ShoppingCarts.Model;

import java.util.HashMap;
import java.util.Map;

import com.fulda.sahaj.demo.Products.Models.Product;

public class ShoppingCart {
    public Map<Product, Integer> products = new HashMap<>();

    public double getTotalPrice() {
        return products.entrySet().stream()
        .mapToDouble(entry -> entry.getKey().getPrice() * entry.getValue())
        .sum();
    }
    public int getTotalQuantity() {
        return products.entrySet().stream()
        .mapToInt(entry -> entry.getValue())
        .sum();
    }

    public int getItemCount(){
        return products.values().stream()
        .mapToInt(Integer::intValue)
        .sum();
    }

    public void addProduct(Product product, int quantity) {
        products.merge(product, quantity, (existingQuantity, newQuantity) -> existingQuantity + newQuantity);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }
}
