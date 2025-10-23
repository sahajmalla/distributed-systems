package com.fulda.sahaj.demo.Controllers;

import com.fulda.sahaj.demo.Models.Product;
import com.fulda.sahaj.demo.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    public List<Product> findProductById(@PathVariable Integer id){
            return productService.findProductById(id);
    }
}
