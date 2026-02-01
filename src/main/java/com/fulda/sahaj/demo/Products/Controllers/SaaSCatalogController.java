package com.fulda.sahaj.demo.Products.Controllers;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import com.fulda.sahaj.demo.TenantConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST Controller for the SaaS Product Catalog API.
 * 
 * <p>This controller uses @RestController which combines @Controller and @ResponseBody,
 * automatically serializing return values to JSON. Unlike the MVC ProductCatalogController
 * which returns Thymeleaf views, this controller returns raw data suitable for
 * API consumption by frontend applications or external services.
 * 
 * <p>All endpoints are prefixed with /saas to avoid URL mapping conflicts
 * with the MVC controllers.
 * 
 * <p>Products are filtered based on the tenant's category configuration.
 * Each tenant can be configured to see only specific product categories
 * (e.g., SALE or STANDARD) via application.properties.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@RestController
@RequestMapping("/saas")
@CrossOrigin(origins = "http://localhost:5173")
public class SaaSCatalogController {

    @Autowired
    private ProductService productService;

    @Autowired
    private TenantConfig tenantConfig;

    /**
     * Retrieves products in the catalog as JSON, filtered by tenant category.
     * 
     * <p>This endpoint returns products based on the tenant's configured category.
     * The tenant ID is read from the X-TENANT-ID header, and the corresponding
     * category is looked up in the tenant configuration mapping.
     * 
     * <p>Optionally, products can be further filtered by color using the query parameter.
     * 
     * @param tenantId the tenant ID from the X-TENANT-ID header
     * @param color optional color filter to narrow down products
     * @return List of Product objects serialized as JSON
     * 
     * @apiNote Example usage:
     *          GET /saas/catalog (with X-TENANT-ID: shop-123) - returns SALE products
     *          GET /saas/catalog (with X-TENANT-ID: shop-abc) - returns STANDARD products
     *          GET /saas/catalog?color=red - further filters by color
     */
    @GetMapping("/catalog")
    public List<Product> getCatalog(
            @RequestHeader("X-TENANT-ID") String tenantId,
            @RequestParam(value = "color", required = false) String color) {
        
        // Get the category configured for this tenant
        String categoryString = tenantConfig.getCategoryForTenant(tenantId);
        
        // If tenant has a category mapping, filter by category
        if (categoryString != null && !categoryString.isBlank()) {
            return productService.getProductsByCategory(categoryString);
        }
        
        // Fallback: if no category mapping, return all products (optionally filtered by color)
        if (color != null && !color.isBlank()) {
            return productService.getProductsByColor(color);
        }
        return productService.getAll(null);
    }
}
