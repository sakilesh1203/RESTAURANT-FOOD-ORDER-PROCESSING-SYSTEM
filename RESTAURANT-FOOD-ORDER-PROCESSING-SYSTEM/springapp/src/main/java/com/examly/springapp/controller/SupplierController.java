package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.List;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

  private final SupplierService service;

  public SupplierController(SupplierService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<Supplier> add(@RequestBody(required = false) Supplier s) {
    if (s == null) return ResponseEntity.badRequest().build();
    return new ResponseEntity<>(service.addSupplier(s), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Supplier>> getAll() {
    List<Supplier> list = service.getAllSuppliers();
    if (list.isEmpty()) return ResponseEntity.noContent().build();
    return ResponseEntity.ok(list);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Supplier> getById(@PathVariable Long id) {
    return ResponseEntity.ok(service.getSupplierById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Supplier> update(@PathVariable Long id, @RequestBody Supplier s) {
    return ResponseEntity.ok(service.updateSupplier(id, s));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete() {
    return ResponseEntity.ok().build();
  }
}

