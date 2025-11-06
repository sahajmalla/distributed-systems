package com.fulda.sahaj.demo.Products.Controllers;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Services.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ProductCatalogController {
 
    @Autowired
    private ProductService productService;

    @GetMapping("/mvc/products")
    public String getProductCatalogPage(Model model) {
        List<Product> products = productService.getAll(null);
        model.addAttribute("products", products);
        return "ProductCatalogPage";
    }
}   
  
