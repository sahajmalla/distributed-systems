package com.fulda.sahaj.demo.ShoppingCarts.Model;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.fulda.sahaj.demo.Products.Models.Product;

public class ShoppingCart {
    public Map<Product, Integer> products = new HashMap<>();
    private boolean voucherApplied = false;
    private BigDecimal originalTotalPrice = BigDecimal.ZERO;
    private BigDecimal effectiveTotalPrice = BigDecimal.ZERO;
    private String currency;

    /**
     * Calculates the total price of all items in the shopping cart.
     * Uses BigDecimal for exact precision in monetary calculations.
     * 
     * @return the total price as BigDecimal, or BigDecimal.ZERO if cart is empty
     */
    public BigDecimal getTotalPrice() {
        return products.entrySet().stream()
            .map(entry -> {
                BigDecimal productPrice = entry.getKey().getPrice();
                BigDecimal quantity = BigDecimal.valueOf(entry.getValue());
                return productPrice.multiply(quantity);
            })
            .reduce(BigDecimal.ZERO, BigDecimal::add);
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

    public boolean isVoucherApplied() {
        return voucherApplied;
    }

    public void setVoucherApplied(boolean voucherApplied) {
        this.voucherApplied = voucherApplied;
    }

    public BigDecimal getOriginalTotalPrice() {
        return originalTotalPrice;
    }

    public void setOriginalTotalPrice(BigDecimal originalTotalPrice) {
        this.originalTotalPrice = originalTotalPrice;
    }

    public BigDecimal getEffectiveTotalPrice() {
        return effectiveTotalPrice;
    }

    public void setEffectiveTotalPrice(BigDecimal effectiveTotalPrice) {
        this.effectiveTotalPrice = effectiveTotalPrice;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
