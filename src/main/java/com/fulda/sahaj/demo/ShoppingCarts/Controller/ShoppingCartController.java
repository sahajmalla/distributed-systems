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
    private final PriceCalculationService priceCalculationService;

    public ShoppingCartController(AddToCartFacade addToCartFacade, ShoppingCartService shoppingCartService, PriceCalculationService priceCalculationService) {
        this.addToCartFacade = addToCartFacade;
        this.shoppingCartService = shoppingCartService;
        this.priceCalculationService = priceCalculationService;
    }

    @GetMapping("/cart")
    public String viewCart(Model model) {
        // Update prices to ensure they're current
        shoppingCartService.getRoundedTotalPrice();
        shoppingCartService.getFinalPrice();
        
        String currentCurrency = addToCartFacade.getCart().getCurrency();
        
        model.addAttribute("cart", addToCartFacade.getCart());
        model.addAttribute("roundedTotalPrice", shoppingCartService.getConvertedTotalPrice(currentCurrency));
        model.addAttribute("finalPrice", shoppingCartService.getConvertedFinalPrice(currentCurrency));
        model.addAttribute("voucherDiscount", shoppingCartService.getConvertedVoucherDiscount(currentCurrency));
        model.addAttribute("voucherPercentage", priceCalculationService.getVoucherPercentage());
        model.addAttribute("voucherApplied", addToCartFacade.getCart().isVoucherApplied());
        model.addAttribute("currency", currentCurrency);
        
        String otherCurrency = "EUR".equals(currentCurrency) ? "USD" : "EUR";
        model.addAttribute("otherCurrency", otherCurrency);
        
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

    @GetMapping("/cart/eur")
    public String convertToEur() {
        shoppingCartService.changeCurrency("EUR");
        return "redirect:/cart";
    }

    @GetMapping("/cart/dollar")
    public String convertToDollar() {
        shoppingCartService.changeCurrency("USD");
        return "redirect:/cart";
    }
}
