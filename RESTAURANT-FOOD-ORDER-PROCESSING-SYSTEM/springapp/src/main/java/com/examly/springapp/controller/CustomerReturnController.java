package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

  private final CustomerReturnService service;

  public CustomerReturnController(CustomerReturnService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<CustomerReturn> addCustomerReturn(
      @RequestBody CustomerReturn customerReturn) {

    return new ResponseEntity<>(service.addCustomerReturn(customerReturn), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns() {
    return new ResponseEntity<>(service.getAllCustomerReturns(), HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<CustomerReturn> getCustomerReturnById(@PathVariable Long id) {
    return new ResponseEntity<>(service.getCustomerReturnById(id), HttpStatus.OK);
  }
}

