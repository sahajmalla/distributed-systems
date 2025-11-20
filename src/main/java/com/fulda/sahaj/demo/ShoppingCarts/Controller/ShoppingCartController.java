package com.fulda.sahaj.demo.ShoppingCarts.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fulda.sahaj.demo.ShoppingCarts.Services.ShoppingCartService;

@Controller
public class ShoppingCartController {
    private final ShoppingCartService shoppingCartService;

    public ShoppingCartController(ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @GetMapping("/cart")
    public String viewCart(Model model) {
        model.addAttribute("cart", shoppingCartService.getCart());
        return "ShoppingCartPage";
    }

    @GetMapping("/cart-add/{id}")
    public String addProductToCart(@PathVariable Integer id) {
        shoppingCartService.addProductToCart(id);
        return "redirect:/cart";
    }
}
