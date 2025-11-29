package com.fulda.sahaj.demo.Products.Services;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class InventoryService {

    private final Map<Long, Integer> stockByProductId = new HashMap<>();

    public InventoryService() {
        // Stock will be initialized by LoadProductDatabase
    }

    public Map<Long, Integer> getCurrentInventorySnapshot() {
        return Collections.unmodifiableMap(stockByProductId);
    }

    public int getStockForProductId(Long productId) {
        return stockByProductId.getOrDefault(productId, 0);
    }

    public synchronized int reduceStockForProductId(Long productId, int quantity) {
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

    public synchronized void setStockForProductId(Long productId, int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock must be non-negative");
        }
        stockByProductId.put(productId, stock);
    }
}

