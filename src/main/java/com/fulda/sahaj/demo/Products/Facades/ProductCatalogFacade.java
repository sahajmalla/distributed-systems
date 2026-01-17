package com.fulda.sahaj.demo.Products.Facades;

import com.fulda.sahaj.demo.Products.DTO.ProductDetailDTO;
import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.InventoryService;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * Facade component for product catalog operations.
 * 
 * <p>This facade provides a simplified interface for retrieving product catalog information
 * by combining product data with inventory stock information. It acts as a layer between
 * controllers and services, encapsulating the logic for converting Product entities to
 * ProductDetailDTOs with enriched stock information.
 * 
 * <p><strong>Dependencies (injected via constructor):</strong>
 * <ul>
 *   <li>{@link ProductService} - Service for retrieving product data from the repository</li>
 *   <li>{@link InventoryService} - Service for retrieving stock information for products</li>
 * </ul>
 * 
 * <p><strong>Provides:</strong>
 * <ul>
 *   <li>Methods to retrieve all catalog products with stock information</li>
 *   <li>Methods to filter products by color with stock information</li>
 *   <li>Methods to retrieve paginated product catalogs</li>
 *   <li>Methods to retrieve product details by ID with stock information</li>
 * </ul>
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class ProductCatalogFacade {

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
     * Constructs a new ProductCatalogFacade with the required dependencies.
     * 
     * @param productService the service for retrieving product data
     * @param inventoryService the service for retrieving stock information
     */
    public ProductCatalogFacade(ProductService productService, InventoryService inventoryService) {
        this.productService = productService;
        this.inventoryService = inventoryService;
    }

    /**
     * Retrieves all products from the catalog with their stock information.
     * 
     * <p>This method fetches all products from the product service and enriches each product
     * with current stock information from the inventory service. The result is a list of
     * ProductDetailDTOs that include both product details and stock status.
     * 
     * @return a list of ProductDetailDTO objects containing product information and stock data
     */
    public List<ProductDetailDTO> getCatalogProducts() {
        return productService
            .getAll(null)
            .stream()
            .map(this::toDto)
            .toList();
    }

    /**
     * Retrieves all products filtered by a specific color with their stock information.
     * 
     * <p>This method fetches products matching the specified color from the product service
     * and enriches each product with current stock information. The color filter is
     * case-insensitive and matches products exactly by their color attribute.
     * 
     * @param color the color to filter products by (case-insensitive)
     * @return a list of ProductDetailDTO objects containing filtered product information and stock data
     */
    public List<ProductDetailDTO> getCatalogProductsByColor(String color) {
        return productService
            .getProductsByColor(color)
            .stream()
            .map(this::toDto)
            .toList();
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

    /**
     * Retrieves paginated catalog products with their stock information.
     * 
     * <p>This method fetches products in a paginated manner from the product service
     * and enriches each product with current stock information. The pagination parameters
     * control how many products are returned per page and which page to retrieve.
     * 
     * @param pageable the pagination information specifying page number, size, and sorting
     * @return a Page containing ProductDetailDTOs with stock information for the requested page
     */
    public Page<ProductDetailDTO> getCatalogProductsPaginated(Pageable pageable) {
        return productService
            .getAllPaginated(pageable)
            .map(this::toDto);
    }

    /**
     * Retrieves paginated catalog products filtered by a specific color with stock information.
     * 
     * <p>This method combines color filtering with pagination. It fetches products matching
     * the specified color in a paginated manner and enriches each product with current
     * stock information. The color filter is case-insensitive.
     * 
     * @param color the color to filter products by (case-insensitive)
     * @param pageable the pagination information specifying page number, size, and sorting
     * @return a Page containing ProductDetailDTOs with stock information for the filtered and paginated results
     */
    public Page<ProductDetailDTO> getCatalogProductsByColorPaginated(String color, Pageable pageable) {
        return productService
            .getProductsByColorPaginated(color, pageable)
            .map(this::toDto);
    }
}

