package com.abhishek.module12.inventory_service.repository;

import com.abhishek.module12.inventory_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
