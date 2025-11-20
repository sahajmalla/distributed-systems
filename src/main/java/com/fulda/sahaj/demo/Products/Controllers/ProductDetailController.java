package com.fulda.sahaj.demo.Products.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fulda.sahaj.demo.Products.DTO.ProductDetailDTO;
import com.fulda.sahaj.demo.Products.Facades.ProductCatalogFacade;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
@Controller
public class ProductDetailController {
    @Autowired
    private ProductCatalogFacade productCatalogFacade;

    @GetMapping("/mvc/products/{id}")
    public String getProductDetailPage(Model model, @PathVariable Integer id) {
        List<ProductDetailDTO> products = productCatalogFacade.getProductDetailsById(id);
        model.addAttribute("products", products);
        return "ProductDetailPage";
    }
}
