package com.productapp.productmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.productapp.productmanagement.entity.Product;
import com.productapp.productmanagement.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // Insert
    @PostMapping
    public Product add(@RequestBody Product product) {
        return service.insert(product);
    }

    // Update
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestParam String name,
                          @RequestParam String status) {
        return service.update(id, name, status);
    }
}