package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.*;
@Repository
public interface PurchaseOrderItemRepo extends JpaRepository<PurchaseOrderItem, Long> {

  List<PurchaseOrderItem> findByPurchaseOrder_PurchaseOrderId(Long orderId);
}

