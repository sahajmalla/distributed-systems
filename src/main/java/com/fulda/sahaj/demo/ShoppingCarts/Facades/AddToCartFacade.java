package com.fulda.sahaj.demo.ShoppingCarts.Facades;

import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Products.Services.InventoryService;
import com.fulda.sahaj.demo.ShoppingCarts.Model.ShoppingCart;
import com.fulda.sahaj.demo.ShoppingCarts.Services.ShoppingCartService;

@Service
public class AddToCartFacade {

    private final ShoppingCartService shoppingCartService;
    private final InventoryService inventoryService;

    public AddToCartFacade(ShoppingCartService shoppingCartService, InventoryService inventoryService) {
        this.shoppingCartService = shoppingCartService;
        this.inventoryService = inventoryService;
    }

    public void addToCart(Integer productId) {
        int stock = inventoryService.getStockForProductId(productId);
        if (stock > 0) {
            shoppingCartService.addProductToCart(productId);
            inventoryService.reduceStockForProductId(productId, 1);
        } else {
            throw new RuntimeException("Product is sold out");
        }
    }

    public ShoppingCart getCart() {
        return shoppingCartService.getCart();
    }
}
