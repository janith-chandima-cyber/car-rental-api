package com.carrental.service;

import com.carrental.exception.ConflictException;
import com.carrental.exception.ResourceNotFoundException;
import com.carrental.model.Customer;
import com.carrental.repository.InMemoryCustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    private final InMemoryCustomerRepository customerRepo;
    public CustomerService(InMemoryCustomerRepository customerRepo) { this.customerRepo = customerRepo; }

    public Customer create(Customer c) {
        if (c.getName() == null || c.getName().isBlank()) throw new IllegalArgumentException("Customer name required");
        if (customerRepo.findByEmail(c.getEmail()).isPresent()) throw new ConflictException("Email already exists: " + c.getEmail());
        return customerRepo.save(c);
    }
    public Customer getById(String id) {
        return customerRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
    }
    public List<Customer> getAll() { return customerRepo.findAll(); }
    public Customer update(String id, Customer updated) {
        Customer existing = getById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setLicenseNumber(updated.getLicenseNumber());
        return customerRepo.save(existing);
    }
    public void delete(String id) {
        if (!customerRepo.existsById(id)) throw new ResourceNotFoundException("Customer not found: " + id);
        customerRepo.deleteById(id);
    }
}
