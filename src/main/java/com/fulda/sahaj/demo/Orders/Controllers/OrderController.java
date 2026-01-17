package com.fulda.sahaj.demo.Orders.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fulda.sahaj.demo.Orders.Adapters.OrderAdapter;
import com.fulda.sahaj.demo.Orders.Models.Order;

import java.math.BigDecimal;

/**
 * Controller for handling order-related requests.
 * 
 * <p>This controller manages order creation and checkout operations.
 * It uses OrderAdapter to finalize orders, which handles the coordination
 * between OrderFacade, OrderService, UserService, and EMailService.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Controller
public class OrderController {

    @Autowired
    private OrderAdapter orderAdapter;

    /**
     * Handles POST requests to checkout and finalize an order.
     * 
     * @param model the Spring model to add attributes for the view
     * @param totalPrice the total price of the shopping cart (from hidden form field)
     * @return the name of the order success template view
     */
    @PostMapping("/checkout")
    public String checkout(Model model, @RequestParam BigDecimal totalPrice) {
        Order order = orderAdapter.finalizeOrder(totalPrice);
        model.addAttribute("order", order);
        return "OrderSuccessPage";
    }
}
