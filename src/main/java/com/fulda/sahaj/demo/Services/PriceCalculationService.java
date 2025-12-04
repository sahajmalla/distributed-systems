package com.fulda.sahaj.demo.Services;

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
 * @author Generated
 * @since 1.0
 */
@Service
public class PriceCalculationService {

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
}

