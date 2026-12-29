package com.carrental.service;

import com.carrental.exception.ResourceNotFoundException;
import com.carrental.model.Rental;
import com.carrental.repository.InMemoryCustomerRepository;
import com.carrental.repository.InMemoryRentalRepository;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class LoyaltyService {
    private final InMemoryCustomerRepository customerRepo;
    private final InMemoryRentalRepository rentalRepo;
    public LoyaltyService(InMemoryCustomerRepository customerRepo, InMemoryRentalRepository rentalRepo) {
        this.customerRepo = customerRepo;
        this.rentalRepo = rentalRepo;
    }
    public Map<String, Object> getCustomerLoyalty(String customerId) {
        if (!customerRepo.existsById(customerId)) throw new ResourceNotFoundException("Customer not found: " + customerId);
        double spent = rentalRepo.findByCustomerId(customerId).stream().mapToDouble(Rental::getTotalCost).sum();
        String tier = spent >= 500 ? "GOLD" : (spent >= 200 ? "SILVER" : "BRONZE");
        return Map.of("customerId", customerId, "totalSpent", spent, "loyaltyTier", tier);
    }
}
