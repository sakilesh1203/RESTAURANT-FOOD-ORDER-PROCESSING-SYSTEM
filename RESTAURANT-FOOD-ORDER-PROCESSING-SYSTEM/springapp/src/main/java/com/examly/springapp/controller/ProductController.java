package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  // ✅ POST
  @PostMapping
  public ResponseEntity<Product> addProduct(@RequestBody(required = false) Product product) {
    if (product == null) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    return new ResponseEntity<>(service.addProduct(product), HttpStatus.CREATED);
  }

  // ✅ GET ALL
  @GetMapping
  public ResponseEntity<List<Product>> getAllProducts() {
    List<Product> products = service.getAllProducts();
    if (products.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(products, HttpStatus.OK);
  }

  // ✅ GET BY ID
  @GetMapping("/{id}")
  public ResponseEntity<Product> getProductById(@PathVariable Long id) {
    return new ResponseEntity<>(service.getProductById(id), HttpStatus.OK);
  }

  // ✅ UPDATE
  @PutMapping("/{id}")
  public ResponseEntity<Product> updateProduct(
      @PathVariable Long id,
      @RequestBody Product product) {

    return new ResponseEntity<>(service.updateProduct(id, product), HttpStatus.OK);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
    service.deleteProduct(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}

