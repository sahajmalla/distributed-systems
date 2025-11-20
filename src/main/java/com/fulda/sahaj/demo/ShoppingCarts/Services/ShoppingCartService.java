package com.fulda.sahaj.demo.ShoppingCarts.Services;

import java.util.Objects;

import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import com.fulda.sahaj.demo.ShoppingCarts.Model.ShoppingCart;

@Service
public class ShoppingCartService {
    private final ProductService productService;
    private final ShoppingCart shoppingCart;

    public ShoppingCartService(ProductService productService) {
        this.productService = productService;
        this.shoppingCart = new ShoppingCart();
    }
    
    public ShoppingCart getCart() {
        return shoppingCart;
    }

    public void addProductToCart(Integer productId) {
        Product product = productService.findProductById(productId).stream()
            .filter(Objects::nonNull)
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Product with id " + productId + " not found"));
        
        shoppingCart.addProduct(product, 1);
    }
}
