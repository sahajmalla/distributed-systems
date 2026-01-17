package com.fulda.sahaj.demo.Services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Service for price calculation operations.
 * 
 * <p>This service provides reusable methods for price-related calculations,
 * ensuring consistent rounding behavior across the application. It centralizes
 * price calculation logic to avoid inconsistencies when dealing with monetary
 * values in different parts of the webshop (e.g., shopping cart totals, currency
 * conversion, voucher application).
 * 
 * <p><strong>Rounding Behavior:</strong>
 * <ul>
 *   <li>Prices are rounded to 2 decimal places (cents)</li>
 *   <li>Uses HALF_UP rounding mode (rounds up from 0.5)</li>
 *   <li>Example: 19.995 rounds to 20.00, 19.994 rounds to 19.99</li>
 * </ul>
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class PriceCalculationService {

    private final String defaultCurrency;
    private final BigDecimal voucherPercentage;

    public PriceCalculationService(
            @Value("${app.currency.default}") String defaultCurrency,
            @Value("${app.discount.percentage:10}") BigDecimal voucherPercentage) {
        this.defaultCurrency = defaultCurrency;
        this.voucherPercentage = voucherPercentage;
    }

    public String getDefaultCurrency() {
        return defaultCurrency;
    }

    public BigDecimal getVoucherPercentage() {
        return voucherPercentage;
    }

    /**
     * Enum representing supported currencies with their conversion rates to EUR.
     * Rates represent how many units of the currency equal 1 EUR.
     * Example: USD(1.10) means 1 EUR = 1.10 USD
     */
    public enum Currency {
        EUR(BigDecimal.ONE),
        USD(BigDecimal.valueOf(1.10));

        private final BigDecimal rateToEur;

        Currency(BigDecimal rateToEur) {
            this.rateToEur = rateToEur;
        }

        public BigDecimal getRateToEur() {
            return rateToEur;
        }
    }

    public BigDecimal roundPrice(BigDecimal price) {
        if (price == null) {
            throw new NullPointerException("Price cannot be null");
        }
        return price.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Converts an amount from one currency to another.
     * All conversions go through EUR as the base currency to avoid rounding errors
     * when converting multiple times.
     * 
     * @param amount the amount to convert
     * @param fromCurrency the source currency
     * @param toCurrency the target currency
     * @return the converted amount rounded to 2 decimal places
     */
    public BigDecimal convertCurrency(BigDecimal amount, Currency fromCurrency, Currency toCurrency) {
        if (amount == null) {
            throw new NullPointerException("Amount cannot be null");
        }
        if (fromCurrency == null || toCurrency == null) {
            throw new NullPointerException("Currency cannot be null");
        }
        
        // If same currency, return rounded amount
        if (fromCurrency == toCurrency) {
            return roundPrice(amount);
        }
        
        // Convert to EUR first, then to target currency
        // This ensures consistent conversion and avoids rounding errors on multiple conversions
        BigDecimal amountInEur;
        if (fromCurrency == Currency.EUR) {
            amountInEur = amount;
        } else {
            // Convert from source currency to EUR: divide by rate (e.g., USD to EUR: divide by 1.10)
            amountInEur = amount.divide(fromCurrency.getRateToEur(), 10, RoundingMode.HALF_UP);
        }
        
        BigDecimal convertedAmount;
        if (toCurrency == Currency.EUR) {
            convertedAmount = amountInEur;
        } else {
            // Convert from EUR to target currency: multiply by rate (e.g., EUR to USD: multiply by 1.10)
            convertedAmount = amountInEur.multiply(toCurrency.getRateToEur());
        }
        
        // Round after conversion
        return roundPrice(convertedAmount);
    }

    /**
     * Applies a percentage voucher discount to a price.
     * The discount is calculated and then rounded to 2 decimal places.
     * 
     * @param price the original price
     * @param voucherPercentage the voucher percentage (e.g., 10 for 10%)
     * @return the discount amount rounded to 2 decimal places
     */
    public BigDecimal applyPercentageVoucher(BigDecimal price, BigDecimal voucherPercentage) {
        if (price == null) {
            throw new NullPointerException("Price cannot be null");
        }
        if (voucherPercentage == null || voucherPercentage.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Voucher percentage cannot be null or negative");
        }
        BigDecimal discount = price.multiply(voucherPercentage).divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
        return roundPrice(discount);
    }
}

