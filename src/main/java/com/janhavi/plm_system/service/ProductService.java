package com.janhavi.plm_system.service;

import com.janhavi.plm_system.entity.Product;
import com.janhavi.plm_system.entity.ProductVersion;
import com.janhavi.plm_system.repository.ProductRepository;
import com.janhavi.plm_system.repository.ProductVersionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductVersionRepository versionRepository;

    public Product createProduct(Product product) {
        if (product.getName() == null || product.getName().isEmpty()) {
            throw new RuntimeException("Name required");
        }

        Product saved = productRepository.save(product);

        ProductVersion v1 = new ProductVersion();
        v1.setProduct(saved);
        v1.setVersion("v1.0");
        v1.setName(saved.getName());
        v1.setDescription(saved.getDescription());
        v1.setCreatedAt(LocalDateTime.now());

        versionRepository.save(v1);

        return saved;
    }

    public ProductVersion updateProduct(Long id, Product updated) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int versionCount = versionRepository.findByProductId(id).size();
        String version = "v1." + versionCount;

        ProductVersion newVersion = new ProductVersion();
        newVersion.setProduct(product);
        newVersion.setVersion(version);
        newVersion.setName(updated.getName());
        newVersion.setDescription(updated.getDescription());
        newVersion.setCreatedAt(LocalDateTime.now());

        return versionRepository.save(newVersion);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<ProductVersion> getVersionHistory(Long productId) {
        List<ProductVersion> versions = versionRepository.findByProductId(productId);
        versions.sort((a, b) -> a.getCreatedAt().compareTo(b.getCreatedAt()));
        return versions;
    }

    public ProductVersion getLatestVersion(Long id) {
        List<ProductVersion> versions = versionRepository.findByProductId(id);

        if (versions.isEmpty()) {
            throw new RuntimeException("No versions found");
        }

        return versions.get(versions.size() - 1);
    }

    public void deleteProduct(Long id) {
        versionRepository.deleteAll(versionRepository.findByProductId(id));
        productRepository.deleteById(id);
    }

    public ProductVersion rollback(Long productId, Long versionId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        ProductVersion oldVersion = versionRepository.findById(versionId)
                .orElseThrow(() -> new RuntimeException("Version not found"));

        int versionCount = versionRepository.findByProductId(productId).size();
        String newVersionNumber = "v1." + versionCount;

        ProductVersion rollbackVersion = new ProductVersion();
        rollbackVersion.setProduct(product);
        rollbackVersion.setVersion(newVersionNumber);
        rollbackVersion.setName(oldVersion.getName());
        rollbackVersion.setDescription(oldVersion.getDescription());
        rollbackVersion.setCreatedAt(java.time.LocalDateTime.now());

        ProductVersion savedVersion = versionRepository.save(rollbackVersion);

        product.setName(oldVersion.getName());
        product.setDescription(oldVersion.getDescription());
        productRepository.save(product);

        return savedVersion;
    }
}