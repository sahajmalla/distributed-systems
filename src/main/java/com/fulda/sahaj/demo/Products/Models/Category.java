package com.fulda.sahaj.demo.Products.Models;

/**
 * Enum representing the category of a product in the catalog.
 * 
 * <p>This enum is used for multi-tenant customization where different
 * tenants may have access to different product categories:
 * <ul>
 *   <li>STANDARD - Regular products available to all tenants</li>
 *   <li>SALE - Discounted products that may be restricted for some tenants</li>
 * </ul>
 * 
 * <p>The category is stored as a String in the database for simplicity,
 * but the enum provides type-safety in the Java code.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
public enum Category {
    /**
     * Standard products - regular priced items available to all tenants.
     */
    STANDARD,
    
    /**
     * Sale products - discounted items that may be restricted for some tenants.
     */
    SALE
}
