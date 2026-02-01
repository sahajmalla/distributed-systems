package com.fulda.sahaj.demo.Products.Repositories;

import com.fulda.sahaj.demo.Products.Models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Using @NamedQuery
    @Query(name = "Product.findAllBlack")
    List<Product> fetchAllBlackProducts();
    
    @Query(name = "Product.findAllRed")
    List<Product> fetchAllRedProducts();
    
    @Query(name = "Product.findAllBlue")
    List<Product> fetchAllBlueProducts();
    
    @Query(name = "Product.findAllGreen")
    List<Product> fetchAllGreenProducts();
    
    @Query(name = "Product.findAllPink")
    List<Product> fetchAllPinkProducts();
    
    @Query(name = "Product.findAllWhite")
    List<Product> fetchAllWhiteProducts();
    
    @Query(name = "Product.findAllSilver")
    List<Product> fetchAllSilverProducts();
    
    @Query(name = "Product.findAllBrown")
    List<Product> fetchAllBrownProducts();
    
    // Generic method using @NamedQuery with parameter
    @Query(name = "Product.findByColor")
    List<Product> findByColor(@Param("color") String color);
    
    // Paginated method for color filtering
    @Query(name = "Product.findByColor")
    Page<Product> findByColor(@Param("color") String color, Pageable pageable);
    
    // Method for filtering by category (for multi-tenant support)
    @Query(name = "Product.findByCategory")
    List<Product> findByCategory(@Param("category") String category);
}

