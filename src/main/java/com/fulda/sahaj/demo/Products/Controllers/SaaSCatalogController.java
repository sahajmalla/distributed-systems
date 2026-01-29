package com.fulda.sahaj.demo.Products.Controllers;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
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
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@RestController
@RequestMapping("/saas")
@CrossOrigin(origins = "http://localhost:5173")
public class SaaSCatalogController {

    @Autowired
    private ProductService productService;

    /**
     * Retrieves all products in the catalog as JSON.
     * 
     * <p>This endpoint returns a list of all products. Optionally, products
     * can be filtered by color using the query parameter.
     * 
     * @param color optional color filter to narrow down products
     * @return List of Product objects serialized as JSON
     * 
     * @apiNote Example usage:
     *          GET /saas/catalog - returns all products
     *          GET /saas/catalog?color=red - returns only red products
     */
    @GetMapping("/catalog")
    public List<Product> getCatalog(
            @RequestParam(value = "color", required = false) String color) {
        
        if (color != null && !color.isBlank()) {
            return productService.getProductsByColor(color);
        }
        return productService.getAll(null);
    }
}
