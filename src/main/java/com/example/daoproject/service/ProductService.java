package com.example.daoproject.service;

import com.example.daoproject.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<String> fetchProductsByCustomerName(String name) {
        return productRepository.getProductNames(name);
    }

    public String getProductsAsString(String name) {
        List<String> products = productRepository.getProductNames(name);

        if (products.isEmpty()) {
            return "No products found for customer: " + name;
        }

        return String.join(", ", products);
    }

    public int getOrderCount(String name) {
        return productRepository.getOrderCountByName(name);
    }
}