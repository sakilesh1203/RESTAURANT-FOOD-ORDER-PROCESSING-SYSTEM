package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

  private final PurchaseOrderItemRepo repo;

  public PurchaseOrderItemServiceImpl(PurchaseOrderItemRepo repo) {
    this.repo = repo;
  }

  @Override
  public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item) {
    return repo.save(item);
  }

  @Override
  public List<PurchaseOrderItem> getAllPurchaseOrderItems() {
    return repo.findAll();
  }

  @Override
  public PurchaseOrderItem getPurchaseOrderItemById(Long id) {
    return repo.findById(id).orElse(null);
  }

  @Override
  public PurchaseOrderItem updatePurchaseOrderItem(Long id, PurchaseOrderItem item) {
    item.setPurchaseOrderItemId(id);
    return repo.save(item);
  }

  // ✅ ADD THIS METHOD (REQUIRED FOR DAY 13)
  @Override
  public List<PurchaseOrderItem> getItemsByOrderId(Long orderId) {
    return repo.findByPurchaseOrder_PurchaseOrderId(orderId);
  }
}

