package com.stockflow.service;

import com.stockflow.model.Product;
import com.stockflow.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.stockflow.dto.ProductRequest;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(ProductRequest request) {
        return productRepository.create(request);
    }

    public Optional<Product> updateProduct(
            Long id, ProductRequest request) {

        return productRepository.update(id, request);
    }

    public boolean deleteProduct(Long id) {
        return productRepository.delete(id);
    }
}