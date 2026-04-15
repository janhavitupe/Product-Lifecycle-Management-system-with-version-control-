package com.janhavi.plm_system.repository;

import com.janhavi.plm_system.entity.ProductVersion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductVersionRepository extends JpaRepository<ProductVersion, Long> {
    List<ProductVersion> findByProductId(Long productId);
    List<ProductVersion> findByProductIdOrderByCreatedAtAsc(Long productId);
}