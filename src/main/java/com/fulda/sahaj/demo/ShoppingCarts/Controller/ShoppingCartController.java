package com.fulda.sahaj.demo.ShoppingCarts.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fulda.sahaj.demo.Services.PriceCalculationService;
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
        // Update prices to ensure they're current
        shoppingCartService.getRoundedTotalPrice();
        shoppingCartService.getFinalPrice();
        
        model.addAttribute("cart", addToCartFacade.getCart());
        model.addAttribute("roundedTotalPrice", shoppingCartService.getRoundedTotalPrice());
        model.addAttribute("finalPrice", shoppingCartService.getFinalPrice());
        model.addAttribute("voucherDiscount", shoppingCartService.getVoucherDiscount());
        model.addAttribute("voucherPercentage", PriceCalculationService.DEFAULT_VOUCHER_PERCENTAGE);
        model.addAttribute("voucherApplied", addToCartFacade.getCart().isVoucherApplied());
        return "ShoppingCartPage";
    }

    @GetMapping("/cart-add/{id}")
    public String addProductToCart(@PathVariable Long id) {
        addToCartFacade.addToCart(id);
        return "redirect:/cart";
    }

    @GetMapping("/cart/voucher")
    public String applyVoucher() {
        addToCartFacade.applyVoucher();
        return "redirect:/cart";
    }

    @GetMapping("/cart/removevoucher")
    public String removeVoucher() {
        addToCartFacade.removeVoucher();
        return "redirect:/cart";
    }
}
