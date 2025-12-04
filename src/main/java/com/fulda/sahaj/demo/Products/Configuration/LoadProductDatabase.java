package com.fulda.sahaj.demo.Products.Configuration;

import com.fulda.sahaj.demo.Products.Models.Product;
import com.fulda.sahaj.demo.Products.Repositories.ProductRepository;
import com.fulda.sahaj.demo.Products.Services.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;

@Configuration
public class LoadProductDatabase {

    private static final Logger log = LoggerFactory.getLogger(LoadProductDatabase.class);

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository, InventoryService inventoryService) {
        return args -> {
            long productCount = repository.count();
            final long MAX_PRODUCTS = 50;
            
            if (productCount >= MAX_PRODUCTS) {
                log.info("Database already contains {} products (max: {}). Skipping product initialization.", productCount, MAX_PRODUCTS);
            } else {
                log.info("Preloading products into database... Current count: {}", productCount);

                Product product1 = new Product(null, "Laptop", new BigDecimal("999.99"), "XL", "red");
                log.info("Preloading " + repository.save(product1));
                
                Product product2 = new Product(null, "Smartphone", new BigDecimal("699.99"), "M", "pink");
                log.info("Preloading " + repository.save(product2));
                
                Product product3 = new Product(null, "Headphones", new BigDecimal("149.99"), "S", "green");
                log.info("Preloading " + repository.save(product3));
                
                Product product4 = new Product(null, "Coffee Maker", new BigDecimal("89.99"), "XXXL", "green");
                log.info("Preloading " + repository.save(product4));
                
                Product product5 = new Product(null, "Office Chair", new BigDecimal("199.99"), "L", "blue");
                log.info("Preloading " + repository.save(product5));
                
                Product product6 = new Product(null, "Wireless Mouse", new BigDecimal("29.99"), "S", "black");
                log.info("Preloading " + repository.save(product6));
                
                Product product7 = new Product(null, "Mechanical Keyboard", new BigDecimal("129.99"), "L", "white");
                log.info("Preloading " + repository.save(product7));
                
                Product product8 = new Product(null, "Monitor", new BigDecimal("299.99"), "XL", "black");
                log.info("Preloading " + repository.save(product8));
                
                Product product9 = new Product(null, "Webcam", new BigDecimal("79.99"), "M", "black");
                log.info("Preloading " + repository.save(product9));
                
                Product product10 = new Product(null, "USB-C Hub", new BigDecimal("49.99"), "S", "silver");
                log.info("Preloading " + repository.save(product10));
                
                Product product11 = new Product(null, "Desk Lamp", new BigDecimal("39.99"), "M", "white");
                log.info("Preloading " + repository.save(product11));
                
                Product product12 = new Product(null, "Standing Desk", new BigDecimal("449.99"), "XXXL", "brown");
                log.info("Preloading " + repository.save(product12));
            }

            log.info("Setting inventory for all products...");
            repository.findAll().forEach(product -> {
                if (inventoryService.getStockForProductId(product.getId()) == 0) {
                    int stock = getStockForProduct(product.getId());
                    inventoryService.setStockForProductId(product.getId(), stock);
                    log.info("Set stock for product ID " + product.getId() + " (" + product.getName() + ") to " + stock);
                }
            });

            log.info("Database initialization completed! Total products: {}", repository.count());
        };
    }

    private int getStockForProduct(Long productId) {
        return switch ((int) (productId % 10)) {
            case 0 -> 5;
            case 1 -> 12;
            case 2 -> 20;
            case 3 -> 3;
            case 4 -> 7;
            case 5 -> 15;
            case 6 -> 8;
            case 7 -> 10;
            case 8 -> 4;
            case 9 -> 18;
            default -> 10;
        };
    }
}

