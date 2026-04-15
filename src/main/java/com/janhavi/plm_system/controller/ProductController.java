package com.janhavi.plm_system.controller;

import com.janhavi.plm_system.entity.Product;
import com.janhavi.plm_system.entity.ProductVersion;
import com.janhavi.plm_system.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.createProduct(product);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @PutMapping("/{id}")
    public ProductVersion update(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @GetMapping("/{id}/versions")
    public List<ProductVersion> getVersions(@PathVariable Long id) {
        return service.getVersionHistory(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Deleted successfully";
    }

    @GetMapping("/{id}/latest")
    public ProductVersion getLatest(@PathVariable Long id) {
        return service.getLatestVersion(id);
    }

    @PostMapping("/{productId}/rollback/{versionId}")
    public ProductVersion rollback(
            @PathVariable Long productId,
            @PathVariable Long versionId) {
        return service.rollback(productId, versionId);
    }
}