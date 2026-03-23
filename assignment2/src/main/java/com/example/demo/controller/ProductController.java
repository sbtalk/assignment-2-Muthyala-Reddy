package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping(path = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> findAllProducts() {
        return ResponseEntity.ok(productService.getAll());
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Product> getOneProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getOne(id));
    }

    @PostMapping(path = "/", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Product> storeEmp(@RequestBody Product p) {
        return ResponseEntity.ok(productService.save(p));
    }

    @GetMapping(path = "/by-category/{category}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.findByCategory(category));
    }

    @GetMapping(path = "/cheaper-than/{price}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> getCheaperThan(@PathVariable Double price) {
        return ResponseEntity.ok(productService.findCheaperThan(price));
    }
}