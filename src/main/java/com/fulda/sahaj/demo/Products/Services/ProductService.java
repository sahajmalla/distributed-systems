package com.fulda.sahaj.demo.Products.Services;

import com.fulda.sahaj.demo.Products.Models.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    public Product addProduct(Product product) {
        if(products.stream().anyMatch(
            p -> p.getId() == product.getId() || 
            p.getName().equals(product.getName()) || 
            p.getSize().equals(product.getSize()) || 
            p.getColor().equals(product.getColor())
            )){
            throw new RuntimeException("Product already exists");   
        }
        products.add(product);
        return product;
    }

    public Product updateProduct(Integer id, Product product) {
        Product existingProduct = products.stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElse(null);
        
        if (existingProduct == null) {
            throw new RuntimeException("Product with ID " + id + " not found");
        }
        
        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setSize(product.getSize());
        existingProduct.setColor(product.getColor());
        
        return existingProduct;
    }

    public List<Product> deleteProduct(Integer id) {
        boolean removed = products.removeIf(product -> product.getId() == id);
        if (!removed) {
            throw new RuntimeException("Product with ID " + id + " not found");
        }
        return products;
    }
}
