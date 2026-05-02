package com.productapp.productmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.productapp.productmanagement.entity.Product;
import com.productapp.productmanagement.repository.ProductRepository;

import java.util.Date;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    // Insert
    public Product insert(Product product) {
        product.setCreatedDate(new Date());
        return repo.save(product);
    }

    // Update
    public Product update(Long id, String name, String status) {
        Product p = repo.findById(id).orElse(null);

        if (p != null) {
            if (name != null) p.setName(name);
            if (status != null) p.setStatus(status);
            return repo.save(p);
        }
        return null;
    }
}