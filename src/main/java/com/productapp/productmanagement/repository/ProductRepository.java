package com.productapp.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.productapp.productmanagement.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}