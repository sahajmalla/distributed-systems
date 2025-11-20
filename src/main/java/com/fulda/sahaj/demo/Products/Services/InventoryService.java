package com.fulda.sahaj.demo.Products.Services;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class InventoryService {

    private final Map<Integer, Integer> stockByProductId = new HashMap<>();

    public InventoryService() {
        stockByProductId.put(1, 5);
        stockByProductId.put(2, 12);
        stockByProductId.put(3, 20);
        stockByProductId.put(4, 3);
        stockByProductId.put(5, 7);
    }

    public Map<Integer, Integer> getCurrentInventorySnapshot() {
        return Collections.unmodifiableMap(stockByProductId);
    }

    public int getStockForProductId(Integer productId) {
        return stockByProductId.getOrDefault(productId, 0);
    }

    public synchronized int reduceStockForProductId(Integer productId, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be non-negative");
        }
        int currentStock = getStockForProductId(productId);
        if (quantity > currentStock) {
            throw new IllegalArgumentException("Insufficient stock for product " + productId);
        }
        int updatedStock = currentStock - quantity;
        stockByProductId.put(productId, updatedStock);
        return updatedStock;
    }

    public synchronized void setStockForProductId(Integer productId, int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock must be non-negative");
        }
        stockByProductId.put(productId, stock);
    }
}

