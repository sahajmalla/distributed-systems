package com.fulda.sahaj.demo.Products.Facades;

import com.fulda.sahaj.demo.Products.DTO.ProductDetailDTO;
import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.InventoryService;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class ProductCatalogFacade {

    private final ProductService productService;
    private final InventoryService inventoryService;

    public ProductCatalogFacade(ProductService productService, InventoryService inventoryService) {
        this.productService = productService;
        this.inventoryService = inventoryService;
    }

    public List<ProductDetailDTO> getCatalogProducts() {
        return productService
            .getAll(null)
            .stream()
            .map(this::toDto)
            .toList();
    }

    public List<ProductDetailDTO> getCatalogProductsByColor(String color) {
        return productService
            .getProductsByColor(color)
            .stream()
            .map(this::toDto)
            .toList();
    }

    public List<ProductDetailDTO> getProductDetailsById(Long id) {
        return productService.findProductById(id)
            .stream()
            .filter(Objects::nonNull)
            .map(this::toDto)
            .toList();
    }

    private ProductDetailDTO toDto(Product product) {
        int stock = inventoryService.getStockForProductId(product.getId());
        return ProductDetailDTO.from(product, stock);
    }
}

