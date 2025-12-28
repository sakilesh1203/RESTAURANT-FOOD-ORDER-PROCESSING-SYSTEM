package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.List;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

  private final PurchaseOrderService service;

  public PurchaseOrderController(PurchaseOrderService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<PurchaseOrder> add(@RequestBody(required = false) PurchaseOrder po) {
    if (po == null) return ResponseEntity.badRequest().build();
    return new ResponseEntity<>(service.addPurchaseOrder(po), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<PurchaseOrder>> getAll() {
    List<PurchaseOrder> list = service.getAllPurchaseOrders();
    if (list.isEmpty()) return ResponseEntity.noContent().build();
    return ResponseEntity.ok(list);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PurchaseOrder> getById(@PathVariable Long id) {
    return ResponseEntity.ok(service.getPurchaseOrderById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<PurchaseOrder> update(@PathVariable Long id, @RequestBody PurchaseOrder po) {
    return ResponseEntity.ok(service.updatePurchaseOrder(id, po));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete() {
    return ResponseEntity.ok().build();
  }
}

