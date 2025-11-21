package com.fulda.sahaj.demo.ShoppingCarts.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fulda.sahaj.demo.ShoppingCarts.Facades.AddToCartFacade;

@Controller
public class ShoppingCartController {
    private final AddToCartFacade addToCartFacade;

    public ShoppingCartController(AddToCartFacade addToCartFacade) {
        this.addToCartFacade = addToCartFacade;
    }

    @GetMapping("/cart")
    public String viewCart(Model model) {
        model.addAttribute("cart", addToCartFacade.getCart());
        return "ShoppingCartPage";
    }

    @GetMapping("/cart-add/{id}")
    public String addProductToCart(@PathVariable Integer id) {
        addToCartFacade.addToCart(id);
        return "redirect:/cart";
    }
}
