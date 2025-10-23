package com.fulda.sahaj.demo.Services;

import com.fulda.sahaj.demo.Models.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1, "Laptop", 999.99, "XL", "red"));
        products.add(new Product(2, "Smartphone", 699.99, "M", "pink"));
        products.add(new Product(3, "Headphones", 149.99, "S", "green"));
        products.add(new Product(4, "Coffee Maker", 89.99, "XXXL", "green"));
        products.add(new Product(5, "Office Chair", 199.99, "L", "blue"));
    }

    public List<Product> getAll(String filter) {
        if (filter!=null && !filter.isBlank()){
            return products.stream().filter(product -> product.getName().toLowerCase().equals(filter)
                    || product.getColor().toLowerCase().equals(filter)).toList();
        }
        return products;
    }

    public List<Product> findProductById(int id){
        return Collections.singletonList(products.stream().filter(product -> product.getId() == id).findFirst().orElse(null));
    }
}
