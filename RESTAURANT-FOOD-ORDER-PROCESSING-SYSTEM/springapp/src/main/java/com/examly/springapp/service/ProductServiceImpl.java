package com.examly.springapp.service;

import java.util.ArrayList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

  @Autowired
  private final ProductRepo repo;

  public ProductServiceImpl(ProductRepo repo) {
    this.repo = repo;
  }

  public Product addProduct(Product product) {
    return repo.save(product);
  }

  public List<Product> getAllProducts() {
    return repo.findAll();
  }

  public Product getProductById(Long id) {
    return repo.findById(id).orElse(null);
  }

  public Product updateProduct(Long id, Product product) {
    product.setProductId(id);
    return repo.save(product);
  }

  public void deleteProduct(Long id) {
    repo.deleteById(id);
  }
}

