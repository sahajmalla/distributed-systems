package com.fulda.sahaj.demo.Products.Repositories;

import com.fulda.sahaj.demo.Products.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}

