package com.fulda.sahaj.demo.ShoppingCarts.Facades;

import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Products.Services.InventoryService;
import com.fulda.sahaj.demo.ShoppingCarts.Model.ShoppingCart;
import com.fulda.sahaj.demo.ShoppingCarts.Services.ShoppingCartService;

/**
 * Facade component for adding products to shopping cart operations.
 * 
 * <p>This facade provides a simplified interface for managing shopping cart operations
 * by coordinating between the shopping cart service and inventory service. It ensures
 * that products can only be added to the cart when they are in stock, and automatically
 * reduces inventory when items are successfully added.
 * 
 * <p><strong>Dependencies (injected via constructor):</strong>
 * <ul>
 *   <li>{@link ShoppingCartService} - Service for managing shopping cart operations</li>
 *   <li>{@link InventoryService} - Service for checking and updating product stock levels</li>
 * </ul>
 * 
 * <p><strong>Provides:</strong>
 * <ul>
 *   <li>Methods to add products to the shopping cart with stock validation</li>
 *   <li>Methods to retrieve the current shopping cart state</li>
 * </ul>
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class AddToCartFacade {

    /**
     * Service for managing shopping cart operations.
     * Injected via constructor dependency injection.
     */
    private final ShoppingCartService shoppingCartService;
    
    /**
     * Service for checking and updating product stock levels.
     * Injected via constructor dependency injection.
     */
    private final InventoryService inventoryService;

    /**
     * Constructs a new AddToCartFacade with the required dependencies.
     * 
     * @param shoppingCartService the service for managing shopping cart operations
     * @param inventoryService the service for managing product inventory
     */
    public AddToCartFacade(ShoppingCartService shoppingCartService, InventoryService inventoryService) {
        this.shoppingCartService = shoppingCartService;
        this.inventoryService = inventoryService;
    }

    /**
     * Adds a product to the shopping cart if it is available in stock.
     * 
     * <p>This method first checks if the product has available stock. If stock is available,
     * it adds the product to the shopping cart and reduces the inventory by 1. If the product
     * is sold out (stock <= 0), it throws a RuntimeException to prevent adding unavailable items.
     * 
     * @param productId the unique identifier of the product to add to the cart
     * @throws RuntimeException if the product is sold out (stock <= 0)
     */
    public void addToCart(Long productId) {
        int stock = inventoryService.getStockForProductId(productId);
        if (stock > 0) {
            shoppingCartService.addProductToCart(productId);
            inventoryService.reduceStockForProductId(productId, 1);
        } else {
            throw new RuntimeException("Product is sold out");
        }
    }

    /**
     * Retrieves the current shopping cart with all its items.
     * 
     * <p>This method returns the current state of the shopping cart, including all
     * products that have been added. The cart is managed by the ShoppingCartService
     * and typically persists in the session or database.
     * 
     * @return the current ShoppingCart object containing all cart items
     */
    public ShoppingCart getCart() {
        return shoppingCartService.getCart();
    }

    /**
     * Applies the default voucher to the shopping cart.
     * Only one voucher can be applied at a time.
     */
    public void applyVoucher() {
        shoppingCartService.applyVoucher();
    }

    /**
     * Removes the voucher from the shopping cart.
     */
    public void removeVoucher() {
        shoppingCartService.removeVoucher();
    }
}
