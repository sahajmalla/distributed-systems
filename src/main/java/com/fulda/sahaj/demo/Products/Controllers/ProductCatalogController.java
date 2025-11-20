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
        boolean editMode) {
        List<ProductDetailDTO> products = productCatalogFacade.getCatalogProducts();
        model.addAttribute("products", products);
        model.addAttribute("editMode", editMode);
        return "ProductCatalogPage";
    }

    @GetMapping("/mvc/products/delete/{id}")
    public String deleteProduct(@PathVariable Integer id, Model model, 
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
  
