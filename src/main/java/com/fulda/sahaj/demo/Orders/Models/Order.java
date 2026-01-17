package com.fulda.sahaj.demo.Orders.Models;

import java.math.BigDecimal;

/**
 * Model class representing an Order in the webshop system.
 * 
 * <p>This class models an order with its basic attributes including total price
 * and the user ID who placed the order.
 * 
 * <p><strong>Model Attributes:</strong>
 * <ul>
 *   <li>totalPrice - The total price of the order</li>
 *   <li>userId - The identifier of the user who placed the order</li>
 * </ul>
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
public class Order {
    /**
     * The total price of the order.
     * Stored as BigDecimal for exact precision in monetary calculations.
     */
    private BigDecimal totalPrice;
    
    /**
     * The identifier of the user who placed the order.
     */
    private String userId;

    /**
     * Default constructor required for object creation.
     */
    public Order() {
        // Default constructor
    }

    /**
     * Constructs a new Order with all attributes specified.
     * 
     * @param totalPrice the total price of the order
     * @param userId the identifier of the user who placed the order
     */
    public Order(BigDecimal totalPrice, String userId) {
        this.totalPrice = totalPrice;
        this.userId = userId;
    }

    /**
     * Gets the total price of the order.
     * 
     * @return the total price as BigDecimal
     */
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    /**
     * Sets the total price of the order.
     * 
     * @param totalPrice the total price to set
     */
    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    /**
     * Gets the identifier of the user who placed the order.
     * 
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Sets the identifier of the user who placed the order.
     * 
     * @param userId the user ID to set
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }
}
