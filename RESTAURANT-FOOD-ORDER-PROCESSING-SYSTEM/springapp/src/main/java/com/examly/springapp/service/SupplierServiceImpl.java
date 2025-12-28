package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {

  private final SupplierRepo repo;

  public SupplierServiceImpl(SupplierRepo repo) {
    this.repo = repo;
  }

  @Override
  public Supplier addSupplier(Supplier supplier) {
    return repo.save(supplier);
  }

  @Override
  public List<Supplier> getAllSuppliers() {
    return repo.findAll();
  }

  @Override
  public Supplier getSupplierById(Long id) {
    return repo.findById(id).orElse(null);
  }

  @Override
  public Supplier updateSupplier(Long id, Supplier supplier) {
    supplier.setSupplierId(id);
    return repo.save(supplier);
  }
}

