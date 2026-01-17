package com.fulda.sahaj.demo.Orders.Services;

import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Orders.Models.Order;

import java.math.BigDecimal;

/**
 * Service for handling order-related operations.
 * 
 * <p>This service provides methods for finalizing orders and managing
 * order-related business logic.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class OrderService {

    // Circular dependency demonstration - COMMENTED OUT
    // @Autowired
    // private UserService userService;

    /**
     * Finalizes an order with the given total price and user ID.
     * 
     * @param totalPrice the total price of the order
     * @param userId the identifier of the user placing the order
     * @return the created Order object
     */
    public Order finalizeOrder(BigDecimal totalPrice, String userId) {
        return new Order(totalPrice, userId);
    }

    // Circular dependency demonstration - COMMENTED OUT
    // /**
    //  * Finalizes an order with the given total price.
    //  * Fetches the userId from UserService directly.
    //  * 
    //  * This method creates a circular dependency with UserService.
    //  * 
    //  * @param total the total price of the order
    //  * @return the created Order object
    //  */
    // public Order finalizeOrderWithTotal(BigDecimal total) {
    //     String userId = userService.getUserId();
    //     return new Order(total, userId);
    // }

    // Circular dependency demonstration - COMMENTED OUT
    // /**
    //  * Gets the most recent order for a user.
    //  * 
    //  * @param userId the identifier of the user
    //  * @return the most recent Order for the user (simplified as zero order)
    //  */
    // public Order getRecentOrderForUser(String userId) {
    //     return new Order(BigDecimal.ZERO, userId);
    // }
}
