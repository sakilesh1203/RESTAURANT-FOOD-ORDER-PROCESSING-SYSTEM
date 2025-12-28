package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

  private final PurchaseOrderItemService service;

  public PurchaseOrderItemController(PurchaseOrderItemService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(
      @RequestBody PurchaseOrderItem item) {

    return new ResponseEntity<>(service.addPurchaseOrderItem(item), HttpStatus.CREATED);
  }

  @GetMapping("/order/{id}")
  public ResponseEntity<List<PurchaseOrderItem>> getItemsByOrderId(
      @PathVariable Long id) {

    return new ResponseEntity<>(service.getItemsByOrderId(id), HttpStatus.OK);
  }
}

