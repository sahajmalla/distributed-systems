package com.fulda.sahaj.demo.Services;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;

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
 * @author Generated
 * @since 1.0
 */
@Service
public class PriceCalculationService {

    /**
     * The default voucher percentage (10%) used for discount calculations.
     * This constant ensures the voucher value is defined in one place and
     * can be referenced throughout the application.
     */
    public static final BigDecimal DEFAULT_VOUCHER_PERCENTAGE = BigDecimal.valueOf(10);

    public enum CurrencyRateToEur {
        USD(BigDecimal.valueOf(1.10)),
        GBP(BigDecimal.valueOf(0.85)),
        JPY(BigDecimal.valueOf(130.00)),
        CHF(BigDecimal.valueOf(1.05)),
        CAD(BigDecimal.valueOf(1.40)),
        AUD(BigDecimal.valueOf(1.50)),
        NZD(BigDecimal.valueOf(1.60));

        private final BigDecimal rate;

        CurrencyRateToEur(BigDecimal rate) {
            this.rate = rate;
        }

        public BigDecimal getRate() {
            return rate;    
        }
    }

    /**
     * Rounds a price to 2 decimal places (cents) using HALF_UP rounding mode.
     * 
     * <p>This method ensures that all prices in the webshop are consistently
     * rounded to cents. The HALF_UP rounding mode means that values at exactly
     * 0.5 or above are rounded up, while values below 0.5 are rounded down.
     * 
     * <p><strong>Examples:</strong>
     * <ul>
     *   <li>19.995 → 20.00 (rounds up)</li>
     *   <li>19.994 → 19.99 (rounds down)</li>
     *   <li>19.9950 → 20.00 (rounds up)</li>
     *   <li>10.001 → 10.00 (rounds down)</li>
     * </ul>
     * 
     * <p>This method is intended to be used for:
     * <ul>
     *   <li>Rounding shopping cart totals</li>
     *   <li>Rounding prices after currency conversion</li>
     *   <li>Rounding prices after voucher/discount application</li>
     *   <li>Any other price calculations that require consistent rounding</li>
     * </ul>
     * 
     * @param price the price to round, must not be null
     * @return the rounded price with exactly 2 decimal places
     * @throws NullPointerException if price is null
     */
    public BigDecimal roundPrice(BigDecimal price) {
        if (price == null) {
            throw new NullPointerException("Price cannot be null");
        }
        return price.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal convertCurrency(BigDecimal amount, Currency fromCurrency, Currency toCurrency) {
        if (fromCurrency == null || toCurrency == null) {
            throw new NullPointerException("Currency cannot be null");
        }
        return amount.multiply(CurrencyRateToEur.valueOf(fromCurrency.toString()).getRate()).divide(CurrencyRateToEur.valueOf(toCurrency.toString()).getRate());
    }

    public BigDecimal applyPercentageVoucher(BigDecimal price, BigDecimal voucherPercentage) {
        if (voucherPercentage == null || voucherPercentage.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Voucher percentage cannot be null or negative");
        }
        return price.multiply(voucherPercentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}

