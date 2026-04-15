package com.janhavi.plm_system.repository;

import com.janhavi.plm_system.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}