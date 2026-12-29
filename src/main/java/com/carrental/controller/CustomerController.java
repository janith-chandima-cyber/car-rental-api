package com.carrental.controller;

import com.carrental.model.Customer;
import com.carrental.model.Rental;
import com.carrental.service.CustomerService;
import com.carrental.service.RentalService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;
    private final RentalService rentalService;
    public CustomerController(CustomerService customerService, RentalService rentalService) {
        this.customerService = customerService;
        this.rentalService = rentalService;
    }

    @Operation(summary = "Register a customer")
    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer c) { return ResponseEntity.status(HttpStatus.CREATED).body(customerService.create(c)); }

    @Operation(summary = "List all customers")
    @GetMapping
    public ResponseEntity<List<Customer>> list() { return ResponseEntity.ok(customerService.getAll()); }

    @Operation(summary = "Get customer by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Customer> get(@PathVariable String id) { return ResponseEntity.ok(customerService.getById(id)); }

    @Operation(summary = "Get rentals for a customer (One-to-Many)")
    @GetMapping("/{id}/rentals")
    public ResponseEntity<List<Rental>> rentals(@PathVariable String id) {
        customerService.getById(id);
        return ResponseEntity.ok(rentalService.getByCustomer(id));
    }

    @Operation(summary = "Update a customer")
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable String id, @RequestBody Customer c) { return ResponseEntity.ok(customerService.update(id, c)); }

    @Operation(summary = "Delete a customer")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) { customerService.delete(id); return ResponseEntity.noContent().build(); }
}
