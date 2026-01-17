package com.fulda.sahaj.demo.Products.Facades;

import com.fulda.sahaj.demo.Products.DTO.ProductDetailDTO;
import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.InventoryService;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * Facade component for product detail operations.
 * 
 * <p>This facade provides a simplified interface for retrieving detailed product information
 * by combining product data with inventory stock information. It specializes in operations
 * related to individual product details rather than catalog listings.
 * 
 * <p><strong>Dependencies (injected via constructor):</strong>
 * <ul>
 *   <li>{@link ProductService} - Service for retrieving product data from the repository</li>
 *   <li>{@link InventoryService} - Service for retrieving stock information for products</li>
 * </ul>
 * 
 * <p><strong>Provides:</strong>
 * <ul>
 *   <li>Methods to retrieve product details by ID with stock information</li>
 *   <li>Methods to retrieve raw Product entities by ID</li>
 * </ul>
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class ProductDetailFacade {

    /**
     * Service for retrieving product data from the repository.
     * Injected via constructor dependency injection.
     */
    private final ProductService productService;
    
    /**
     * Service for retrieving stock information for products.
     * Injected via constructor dependency injection.
     */
    private final InventoryService inventoryService;

    /**
     * Constructs a new ProductDetailFacade with the required dependencies.
     * 
     * @param productService the service for retrieving product data
     * @param inventoryService the service for retrieving stock information
     */
    public ProductDetailFacade(ProductService productService, InventoryService inventoryService) {
        this.productService = productService;
        this.inventoryService = inventoryService;
    }

    /**
     * Retrieves product details for a specific product by its ID with stock information.
     * 
     * <p>This method fetches a single product by its unique identifier and enriches it
     * with current stock information. If the product is not found, an empty list is returned.
     * The method filters out null products to handle cases where the product doesn't exist.
     * 
     * @param id the unique identifier of the product to retrieve
     * @return a list containing a single ProductDetailDTO if found, or an empty list if not found
     */
    public List<ProductDetailDTO> getProductDetailsById(Long id) {
        return productService.findProductById(id)
            .stream()
            .filter(Objects::nonNull)
            .map(this::toDto)
            .toList();
    }

    /**
     * Retrieves a raw Product entity by its ID without stock information.
     * 
     * <p>This method fetches a product entity directly from the product service without
     * enriching it with stock information. Useful when only basic product data is needed
     * without inventory details.
     * 
     * @param id the unique identifier of the product to retrieve
     * @return a list containing a single Product entity if found, or an empty list if not found
     */
    public List<Product> findProductById(Long id) {
        return productService.findProductById(id);
    }

    /**
     * Converts a Product entity to a ProductDetailDTO with stock information.
     * 
     * <p>This private helper method retrieves the current stock for a product from the
     * inventory service and creates a ProductDetailDTO that combines the product's
     * basic information with its stock status.
     * 
     * @param product the Product entity to convert
     * @return a ProductDetailDTO containing the product information and stock data
     */
    private ProductDetailDTO toDto(Product product) {
        int stock = inventoryService.getStockForProductId(product.getId());
        return ProductDetailDTO.from(product, stock);
    }
}

