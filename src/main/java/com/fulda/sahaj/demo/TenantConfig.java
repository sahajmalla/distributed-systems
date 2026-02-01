package com.fulda.sahaj.demo;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

/**
 * Configuration class for tenant-specific settings.
 * 
 * <p>This class uses @ConfigurationProperties to automatically bind
 * properties with the "tenant" prefix from application.properties.
 * The mapping property creates a Map from tenant IDs to their
 * corresponding product category preferences.
 * 
 * <p>Example configuration in application.properties:
 * <pre>
 * tenant.mapping.shop-123=SALE
 * tenant.mapping.shop-abc=STANDARD
 * </pre>
 * 
 * <p>This allows customizing which product categories each tenant
 * can access without modifying Java code - only the external
 * configuration file needs to be changed.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Configuration
@ConfigurationProperties(prefix = "tenant")
public class TenantConfig {

    /**
     * Map of tenant IDs to their category preferences.
     * Key: tenant ID (e.g., "shop-123")
     * Value: category name (e.g., "SALE" or "STANDARD")
     */
    private Map<String, String> mapping;

    /**
     * Gets the tenant-to-category mapping.
     * 
     * @return Map of tenant IDs to category names
     */
    public Map<String, String> getMapping() {
        return mapping;
    }

    /**
     * Sets the tenant-to-category mapping.
     * 
     * @param mapping Map of tenant IDs to category names
     */
    public void setMapping(Map<String, String> mapping) {
        this.mapping = mapping;
    }

    /**
     * Gets the category for a specific tenant.
     * 
     * @param tenantId the tenant ID
     * @return the category name for the tenant, or null if not found
     */
    public String getCategoryForTenant(String tenantId) {
        if (mapping == null) {
            return null;
        }
        return mapping.get(tenantId);
    }
}
