package com.fulda.sahaj.demo.Products.Controllers;

import com.fulda.sahaj.demo.Products.DTO.ProductDetailDTO;
import com.fulda.sahaj.demo.Products.Facades.ProductCatalogFacade;
import com.fulda.sahaj.demo.Products.Services.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.List;

@Controller
public class ProductCatalogController {
 
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductCatalogFacade productCatalogFacade;

    @GetMapping("/mvc/products")
    public String getProductCatalogPage(
        Model model,
        @RequestParam (value="mode", required = false, defaultValue = "false") 
        boolean editMode,
        @RequestParam (value="color", required = false) 
        String color) {
        List<ProductDetailDTO> products;
        if (color != null && !color.isBlank()) {
            products = productCatalogFacade.getCatalogProductsByColor(color);
        } else {
            products = productCatalogFacade.getCatalogProducts();
        }
        model.addAttribute("products", products);
        model.addAttribute("editMode", editMode);
        model.addAttribute("selectedColor", color);
        return "ProductCatalogPage";
    }

    @GetMapping("/mvc/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id, Model model, 
    @RequestParam (value="mode", required = false, defaultValue = "true") 
    boolean editMode) {
        try{
            productService.deleteProduct(id);
            List<ProductDetailDTO> products = productCatalogFacade.getCatalogProducts();
            model.addAttribute("products", products);
            model.addAttribute("editMode", editMode);
            return "ProductCatalogPage";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "ProductCatalogPage";
        }
    }
}   
  
