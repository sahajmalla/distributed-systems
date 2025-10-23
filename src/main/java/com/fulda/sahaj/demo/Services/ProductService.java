package com.fulda.sahaj.demo.Services;

import com.fulda.sahaj.demo.Models.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1, "Laptop", 999.99));
        products.add(new Product(2, "Smartphone", 699.99));
        products.add(new Product(3, "Headphones", 149.99));
        products.add(new Product(4, "Coffee Maker", 89.99));
        products.add(new Product(5, "Office Chair", 199.99));
    }

    public List<Product> getAll() {
        return products;
    }
}
