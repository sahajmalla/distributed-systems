package com.fulda.sahaj.demo.ShoppingCarts.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fulda.sahaj.demo.ShoppingCarts.Facades.AddToCartFacade;
import com.fulda.sahaj.demo.ShoppingCarts.Services.ShoppingCartService;

@Controller
public class ShoppingCartController {
    private final AddToCartFacade addToCartFacade;
    private final ShoppingCartService shoppingCartService;

    public ShoppingCartController(AddToCartFacade addToCartFacade, ShoppingCartService shoppingCartService) {
        this.addToCartFacade = addToCartFacade;
        this.shoppingCartService = shoppingCartService;
    }

    @GetMapping("/cart")
    public String viewCart(Model model) {
        model.addAttribute("cart", addToCartFacade.getCart());
        model.addAttribute("roundedTotalPrice", shoppingCartService.getRoundedTotalPrice());
        return "ShoppingCartPage";
    }

    @GetMapping("/cart-add/{id}")
    public String addProductToCart(@PathVariable Long id) {
        addToCartFacade.addToCart(id);
        return "redirect:/cart";
    }
}
