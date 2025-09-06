package com.micro.service;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import com.micro.model.Product;
import com.micro.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @CircuitBreaker(name = "inventoryService", fallbackMethod = "fallbackGetAllProducts")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> fallbackGetAllProducts(Throwable throwable) {
        return Collections.emptyList();  // return an empty list in case of failure
    }
}
