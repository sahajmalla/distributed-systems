package com.fulda.sahaj.demo.ShoppingCarts.Services;

import java.math.BigDecimal;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import com.fulda.sahaj.demo.Services.PriceCalculationService;
import com.fulda.sahaj.demo.ShoppingCarts.Model.ShoppingCart;

@Service
public class ShoppingCartService {
    private final ProductService productService;
    private final PriceCalculationService priceCalculationService;
    private final ShoppingCart shoppingCart;

    public ShoppingCartService(ProductService productService, PriceCalculationService priceCalculationService) {
        this.productService = productService;
        this.priceCalculationService = priceCalculationService;
        this.shoppingCart = new ShoppingCart();
        this.shoppingCart.setCurrency(priceCalculationService.getDefaultCurrency());
    }
    
    public ShoppingCart getCart() {
        return shoppingCart;
    }

    /**
     * Gets the total price of the shopping cart rounded to 2 decimal places.
     * 
     * <p>This method calculates the total price of all items in the cart and
     * rounds it to 2 decimal places (cents) using the PriceCalculationService
     * to ensure consistent rounding behavior across the application.
     * 
     * @return the rounded total price as BigDecimal with exactly 2 decimal places
     */
    public BigDecimal getRoundedTotalPrice() {
        BigDecimal totalPrice = shoppingCart.getTotalPrice();
        BigDecimal roundedPrice = priceCalculationService.roundPrice(totalPrice);
        // Update original total price (before voucher)
        shoppingCart.setOriginalTotalPrice(roundedPrice);
        return roundedPrice;
    }

    public void addProductToCart(Long productId) {
        Product product = productService.findProductById(productId).stream()
            .filter(Objects::nonNull)
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Product with id " + productId + " not found"));
        
        shoppingCart.addProduct(product, 1);
    }

    /**
     * Applies the default voucher to the shopping cart and updates prices.
     * Only one voucher can be applied at a time.
     */
    public void applyVoucher() {
        shoppingCart.setVoucherApplied(true);
        updatePrices();
    }

    /**
     * Removes the voucher from the shopping cart and updates prices.
     */
    public void removeVoucher() {
        shoppingCart.setVoucherApplied(false);
        updatePrices();
    }

    /**
     * Updates the original and effective total prices based on voucher status.
     */
    private void updatePrices() {
        BigDecimal originalPrice = getRoundedTotalPrice();
        shoppingCart.setOriginalTotalPrice(originalPrice);
        
        if (shoppingCart.isVoucherApplied()) {
            BigDecimal discount = priceCalculationService.applyPercentageVoucher(
                originalPrice, 
                priceCalculationService.getVoucherPercentage()
            );
            BigDecimal effectivePrice = priceCalculationService.roundPrice(originalPrice.subtract(discount));
            shoppingCart.setEffectiveTotalPrice(effectivePrice);
        } else {
            shoppingCart.setEffectiveTotalPrice(originalPrice);
        }
    }

    /**
     * Gets the total price after applying voucher discount if voucher is applied.
     * 
     * @return the final price after voucher discount (if applicable), rounded to 2 decimal places
     */
    public BigDecimal getFinalPrice() {
        updatePrices();
        return shoppingCart.getEffectiveTotalPrice();
    }

    /**
     * Gets the voucher discount amount if voucher is applied.
     * 
     * @return the discount amount rounded to 2 decimal places, or BigDecimal.ZERO if no voucher is applied
     */
    public BigDecimal getVoucherDiscount() {
        if (shoppingCart.isVoucherApplied()) {
            BigDecimal originalPrice = shoppingCart.getOriginalTotalPrice();
            if (originalPrice.compareTo(BigDecimal.ZERO) == 0) {
                originalPrice = getRoundedTotalPrice();
            }
            return priceCalculationService.applyPercentageVoucher(
                originalPrice, 
                priceCalculationService.getVoucherPercentage()
            );
        }
        return BigDecimal.ZERO;
    }

    /**
     * Gets the total price converted to the specified currency using PriceCalculationService.
     * The base price is always calculated in the default currency (EUR) and then converted.
     * This ensures consistent conversion and avoids rounding errors on multiple conversions.
     * 
     * @param displayCurrency the currency to display (e.g., "EUR", "USD")
     * @return the converted price rounded to 2 decimal places, or base price if displayCurrency is default
     */
    public BigDecimal getConvertedTotalPrice(String displayCurrency) {
        BigDecimal basePrice = getRoundedTotalPrice();
        PriceCalculationService.Currency fromCurrency = PriceCalculationService.Currency.valueOf(priceCalculationService.getDefaultCurrency());
        PriceCalculationService.Currency toCurrency = PriceCalculationService.Currency.valueOf(displayCurrency);
        return priceCalculationService.convertCurrency(basePrice, fromCurrency, toCurrency);
    }

    /**
     * Gets the final price (after voucher) converted to the specified currency.
     * Always converts from the base currency to avoid rounding errors.
     * 
     * @param displayCurrency the currency to display (e.g., "EUR", "USD")
     * @return the converted final price rounded to 2 decimal places
     */
    public BigDecimal getConvertedFinalPrice(String displayCurrency) {
        BigDecimal baseFinalPrice = getFinalPrice();
        PriceCalculationService.Currency fromCurrency = PriceCalculationService.Currency.valueOf(priceCalculationService.getDefaultCurrency());
        PriceCalculationService.Currency toCurrency = PriceCalculationService.Currency.valueOf(displayCurrency);
        return priceCalculationService.convertCurrency(baseFinalPrice, fromCurrency, toCurrency);
    }

    /**
     * Gets the voucher discount converted to the specified currency.
     * Always converts from the base currency to avoid rounding errors.
     * 
     * @param displayCurrency the currency to display (e.g., "EUR", "USD")
     * @return the converted discount rounded to 2 decimal places
     */
    public BigDecimal getConvertedVoucherDiscount(String displayCurrency) {
        BigDecimal baseDiscount = getVoucherDiscount();
        PriceCalculationService.Currency fromCurrency = PriceCalculationService.Currency.valueOf(priceCalculationService.getDefaultCurrency());
        PriceCalculationService.Currency toCurrency = PriceCalculationService.Currency.valueOf(displayCurrency);
        return priceCalculationService.convertCurrency(baseDiscount, fromCurrency, toCurrency);
    }

    /**
     * Changes the currency of the shopping cart.
     * 
     * @param currency the new currency code (e.g., "EUR", "USD")
     */
    public void changeCurrency(String currency) {
        shoppingCart.setCurrency(currency);
    }
}
