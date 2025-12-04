package com.fulda.sahaj.demo.Products.Controllers;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.ProductService;
import com.fulda.sahaj.demo.Shared.ApiResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class ProductController {
    @Autowired
    private ProductService productService;

        @GetMapping("/products")
    public List<Product> getAll(@RequestParam(required = false) String filter) {
        return productService.getAll(filter);
    }

    @GetMapping("/products/{id}")
    public List<Product> findProductById(@PathVariable Long id){
            return productService.findProductById(id);
    }

    @PostMapping("/api/products")
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody Product product) {
        try{
            product = productService.addProduct(product);
            ApiResponse<Product> response = new ApiResponse<>("Product created successfully", product);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            ApiResponse<Product> response = new ApiResponse<>(e.getMessage(), null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/products")
    public String createProductForm(@RequestParam(required = false) Long id, @RequestParam String name, @RequestParam String price, @RequestParam String size, @RequestParam String color) {
        try{
            Long productId = (id != null && id == 0) ? null : id;
            Product product = new Product(productId, name, new BigDecimal(price), size, color);
            product = productService.addProduct(product);
            return "Product created successfully";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    @PutMapping("/api/products/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        try{
            if (product.getId() != null && !product.getId().equals(id)) {
                ApiResponse<Product> response = new ApiResponse<>("Product ID in path does not match ID in request body", null);
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
            
            Product updatedProduct = productService.updateProduct(id, product);
            ApiResponse<Product> response = new ApiResponse<>("Product updated successfully", updatedProduct);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                ApiResponse<Product> response = new ApiResponse<>(e.getMessage(), null);
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }
            ApiResponse<Product> response = new ApiResponse<>(e.getMessage(), null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            ApiResponse<Product> response = new ApiResponse<>(e.getMessage(), null);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/api/products/{id}")
    public ResponseEntity<ApiResponse<List<Product>>> deleteProduct(@PathVariable Long id) {
        try{
            List<Product> remainingProducts = productService.deleteProduct(id);
            ApiResponse<List<Product>> response = new ApiResponse<>("Product deleted successfully", remainingProducts);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                ApiResponse<List<Product>> response = new ApiResponse<>(e.getMessage(), null);
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }
            ApiResponse<List<Product>> response = new ApiResponse<>(e.getMessage(), null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            ApiResponse<List<Product>> response = new ApiResponse<>(e.getMessage(), null);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
