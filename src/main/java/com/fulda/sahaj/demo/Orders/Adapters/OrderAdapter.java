package com.fulda.sahaj.demo.Orders.Adapters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Orders.Facades.OrderFacade;
import com.fulda.sahaj.demo.Orders.Models.Order;
import com.fulda.sahaj.demo.Orders.Services.EMailService;

import java.math.BigDecimal;

/**
 * Adapter component for order operations with email notification.
 * 
 * <p>This adapter acts as middleware between the OrderController and OrderFacade,
 * handling operation inconsistencies by ensuring that email notifications are sent
 * whenever an order is finalized.
 * 
 * <p>This adapter fixes the operation inconsistency by coordinating both
 * OrderFacade.finalizeOrder() and EMailService.sendEMail() calls, ensuring
 * that email sending is always triggered when an order is finalized.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class OrderAdapter {

    @Autowired
    private OrderFacade orderFacade;

    @Autowired
    private EMailService emailService;

    /**
     * Finalizes an order and sends a confirmation email.
     * 
     * <p>This method acts as an adapter, fixing the operation inconsistency
     * by ensuring that both order finalization and email sending occur together.
     * The adapter retrieves the userId from the Order returned by OrderFacade
     * and uses it to send the email.
     * 
     * @param totalPrice the total price of the order
     * @return the created Order object with totalPrice and userId
     */
    public Order finalizeOrder(BigDecimal totalPrice) {
        // Finalize the order through the facade
        Order order = orderFacade.finalizeOrder(totalPrice);
        
        // Send confirmation email using the userId from the order
        emailService.sendEMail(order.getUserId());
        
        return order;
    }
}
