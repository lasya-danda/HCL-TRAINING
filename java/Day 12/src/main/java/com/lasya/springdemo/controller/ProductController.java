
package com.lasya.springdemo.controller;

import com.lasya.springdemo.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    // Create the data
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        products.add(product);
        return product;
    }

    // Get method
    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }
}
