package com.fulda.sahaj.demo.Products.Services;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Repositories.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAll(String filter) {
        List<Product> allProducts = repository.findAll();
        if (filter != null && !filter.isBlank()) {
            return allProducts.stream()
                    .filter(product -> product.getName().toLowerCase().equals(filter.toLowerCase())
                            || product.getColor().toLowerCase().equals(filter.toLowerCase()))
                    .toList();
        }
        return allProducts;
    }

    public List<Product> findProductById(Long id) {
        Optional<Product> product = repository.findById(id);
        return product.map(Collections::singletonList).orElse(Collections.emptyList());
    }

    public Product addProduct(Product product) {
        List<Product> existingProducts = repository.findAll();
        if (existingProducts.stream().anyMatch(
                p -> (p.getId() != null && product.getId() != null && p.getId().equals(product.getId())) ||
                        (p.getName().equals(product.getName()) &&
                                p.getSize().equals(product.getSize()) &&
                                p.getColor().equals(product.getColor())))) {
            throw new RuntimeException("Product already exists");
        }
        if (product.getId() != null && product.getId() == 0L) {
            product.setId(null);
        }
        return repository.save(product);
    }

    public Product updateProduct(Long id, Product product) {
        Optional<Product> existingProductOpt = repository.findById(id);
        
        if (existingProductOpt.isEmpty()) {
            throw new RuntimeException("Product with ID " + id + " not found");
        }
        
        Product existingProduct = existingProductOpt.get();
        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setSize(product.getSize());
        existingProduct.setColor(product.getColor());
        
        return repository.save(existingProduct);
    }

    public List<Product> deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product with ID " + id + " not found");
        }
        repository.deleteById(id);
        return repository.findAll();
    }

    public List<Product> getProductsByColor(String color) {
        if (color == null || color.isBlank()) {
            return repository.findAll();
        }
        return repository.findByColor(color.toLowerCase());
    }

    // Specific color methods using repository
    public List<Product> getBlackProducts() {
        return repository.fetchAllBlackProducts();
    }

    public List<Product> getRedProducts() {
        return repository.fetchAllRedProducts();
    }

    public List<Product> getBlueProducts() {
        return repository.fetchAllBlueProducts();
    }

    public List<Product> getGreenProducts() {
        return repository.fetchAllGreenProducts();
    }

    public List<Product> getPinkProducts() {
        return repository.fetchAllPinkProducts();
    }

    public List<Product> getWhiteProducts() {
        return repository.fetchAllWhiteProducts();
    }

    public List<Product> getSilverProducts() {
        return repository.fetchAllSilverProducts();
    }

    public List<Product> getBrownProducts() {
        return repository.fetchAllBrownProducts();
    }

    /**
     * Retrieves all products with pagination support.
     * 
     * @param pageable the pagination information
     * @return a Page containing the requested products
     */
    public Page<Product> getAllPaginated(Pageable pageable) {
        return repository.findAll(pageable);
    }

    /**
     * Retrieves products filtered by color with pagination support.
     * 
     * @param color the color to filter by (case-insensitive)
     * @param pageable the pagination information
     * @return a Page containing the filtered products
     */
    public Page<Product> getProductsByColorPaginated(String color, Pageable pageable) {
        if (color == null || color.isBlank()) {
            return repository.findAll(pageable);
        }
        return repository.findByColor(color.toLowerCase(), pageable);
    }

    /**
     * Retrieves products filtered by category.
     * Used for multi-tenant filtering where different tenants
     * see different product categories (SALE or STANDARD).
     * 
     * @param category the category to filter by (e.g., "SALE", "STANDARD")
     * @return List of products matching the category
     */
    public List<Product> getProductsByCategory(String category) {
        if (category == null || category.isBlank()) {
            return repository.findAll();
        }
        // Convert to uppercase to match enum values stored in database
        return repository.findByCategory(category.toUpperCase());
    }
}
