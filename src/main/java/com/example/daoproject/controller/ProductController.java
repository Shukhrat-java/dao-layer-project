package com.example.daoproject.controller;

import com.example.daoproject.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }


     //Основной endpoint по заданию
    @GetMapping("/fetch-product")
    public ResponseEntity<?> fetchProduct(@RequestParam String name) {
        List<String> products = productService.fetchProductsByCustomerName(name);

        if (products.isEmpty()) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "No products found for customer: " + name);
            return ResponseEntity.ok(response);
        }

        // Возвращаем первое найденное название продукта
        // (по заданию: "возвращать название продукта")
        String firstProduct = products.get(0);

        Map<String, String> response = new HashMap<>();
        response.put("customer_name", name);
        response.put("product_name", firstProduct);
        response.put("message", "Success");

        return ResponseEntity.ok(response);
    }

    //endpoint: получение всех продуктов
    @GetMapping("/all")
    public ResponseEntity<?> getAllProducts(@RequestParam String name) {
        List<String> products = productService.fetchProductsByCustomerName(name);

        Map<String, Object> response = new HashMap<>();
        response.put("customer_name", name);
        response.put("products", products);
        response.put("count", products.size());
        response.put("order_count", productService.getOrderCount(name));

        return ResponseEntity.ok(response);
    }

    //Endpoint для проверки работы приложения
    @GetMapping("/test")
    public ResponseEntity<Map<String, String>> test() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "DAO Layer Project is running");
        response.put("h2_console", "http://localhost:8080/h2-console");
        return ResponseEntity.ok(response);
    }

    //Endpoint для получения формата ответа
    @GetMapping("/format")
    public ResponseEntity<Map<String, String>> getResponseFormat() {
        Map<String, String> response = new HashMap<>();
        response.put("endpoint", "GET /products/fetch-product");
        response.put("parameter", "name (query parameter)");
        response.put("example", "http://localhost:8080/products/fetch-product?name=alexey");
        response.put("response_example", "{\"customer_name\":\"alexey\",\"product_name\":\"Ноутбук\",\"message\":\"Success\"}");
        return ResponseEntity.ok(response);
    }
}