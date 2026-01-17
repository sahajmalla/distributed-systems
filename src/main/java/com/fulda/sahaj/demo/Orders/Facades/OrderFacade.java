package com.fulda.sahaj.demo.Orders.Facades;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Orders.Models.Order;
import com.fulda.sahaj.demo.Orders.Services.OrderService;
import com.fulda.sahaj.demo.Users.Services.UserService;

import java.math.BigDecimal;

/**
 * Facade component for order operations.
 * 
 * <p>This facade acts as middleware between the OrderController and OrderService,
 * handling parameter inconsistencies by fetching the userId from UserService
 * and passing it along with the totalPrice to OrderService.
 * 
 * <p>This decouples the OrderController from UserService, following the
 * Adapter pattern to fix parameter inconsistencies.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class OrderFacade {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    /**
     * Finalizes an order with the given total price.
     * Fetches the userId from UserService and calls OrderService.finalizeOrder.
     * 
     * <p>This method acts as an adapter, fixing the parameter inconsistency
     * between the controller (which only has totalPrice) and the service
     * (which needs both totalPrice and userId).
     * 
     * @param totalPrice the total price of the order
     * @return the created Order object with totalPrice and userId
     */
    public Order finalizeOrder(BigDecimal totalPrice) {
        String userId = userService.getUserId();
        return orderService.finalizeOrder(totalPrice, userId);
    }
}
