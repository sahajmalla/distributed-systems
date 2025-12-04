package com.fulda.sahaj.demo.ShoppingCarts.Services;

import java.math.BigDecimal;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import com.fulda.sahaj.demo.Services.PriceCalculationService;
import com.fulda.sahaj.demo.ShoppingCarts.Model.ShoppingCart;

@Service
public class ShoppingCartService {
    private final ProductService productService;
    private final PriceCalculationService priceCalculationService;
    private final ShoppingCart shoppingCart;

    public ShoppingCartService(ProductService productService, PriceCalculationService priceCalculationService) {
        this.productService = productService;
        this.priceCalculationService = priceCalculationService;
        this.shoppingCart = new ShoppingCart();
    }
    
    public ShoppingCart getCart() {
        return shoppingCart;
    }

    /**
     * Gets the total price of the shopping cart rounded to 2 decimal places.
     * 
     * <p>This method calculates the total price of all items in the cart and
     * rounds it to 2 decimal places (cents) using the PriceCalculationService
     * to ensure consistent rounding behavior across the application.
     * 
     * @return the rounded total price as BigDecimal with exactly 2 decimal places
     */
    public BigDecimal getRoundedTotalPrice() {
        BigDecimal totalPrice = shoppingCart.getTotalPrice();
        return priceCalculationService.roundPrice(totalPrice);
    }

    public void addProductToCart(Long productId) {
        Product product = productService.findProductById(productId).stream()
            .filter(Objects::nonNull)
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Product with id " + productId + " not found"));
        
        shoppingCart.addProduct(product, 1);
    }
}
