package com.carrental.service;

import com.carrental.exception.ConflictException;
import com.carrental.exception.ResourceNotFoundException;
import com.carrental.model.Rental;
import com.carrental.model.Vehicle;
import com.carrental.repository.InMemoryCustomerRepository;
import com.carrental.repository.InMemoryRentalRepository;
import com.carrental.repository.InMemoryVehicleRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class RentalService {
    private final InMemoryRentalRepository rentalRepo;
    private final InMemoryVehicleRepository vehicleRepo;
    private final InMemoryCustomerRepository customerRepo;
    private final PricingRule pricingRule;

    public RentalService(InMemoryRentalRepository rentalRepo, InMemoryVehicleRepository vehicleRepo,
                         InMemoryCustomerRepository customerRepo, PricingRule pricingRule) {
        this.rentalRepo = rentalRepo;
        this.vehicleRepo = vehicleRepo;
        this.customerRepo = customerRepo;
        this.pricingRule = pricingRule;
    }

    public Rental createRental(String customerId, String vehicleId, LocalDate startDate, LocalDate endDate) {
        if (!customerRepo.existsById(customerId)) throw new ResourceNotFoundException("Customer not found: " + customerId);
        Vehicle vehicle = vehicleRepo.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found: " + vehicleId));

        if (!endDate.isAfter(startDate)) throw new IllegalArgumentException("Return date must be after start date");

        boolean overlaps = rentalRepo.findByVehicleId(vehicleId).stream()
                .filter(r -> "ACTIVE".equalsIgnoreCase(r.getStatus()))
                .anyMatch(r -> startDate.isBefore(r.getEndDate()) && r.getStartDate().isBefore(endDate));
        if (overlaps) throw new ConflictException("Vehicle already rented for overlapping dates: " + vehicleId);

        int days = (int) ChronoUnit.DAYS.between(startDate, endDate);
        double baseCost = vehicle.calculateRentalCost(days);
        double finalCost = pricingRule.apply(baseCost, startDate, endDate);

        String id = "R-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return rentalRepo.save(new Rental(id, customerId, vehicleId, startDate, endDate, finalCost));
    }

    public Rental returnVehicle(String id) {
        Rental r = getById(id);
        if (!"ACTIVE".equalsIgnoreCase(r.getStatus())) throw new ConflictException("Rental already returned: " + id);
        r.setStatus("RETURNED");
        return rentalRepo.save(r);
    }

    public Rental getById(String id) {
        return rentalRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Rental not found: " + id));
    }
    public List<Rental> getAll() { return rentalRepo.findAll(); }
    public List<Rental> getByCustomer(String customerId) { return rentalRepo.findByCustomerId(customerId); }

    public Map<String, Object> getSummary() {
        List<Rental> all = rentalRepo.findAll();
        double revenue = all.stream().mapToDouble(Rental::getTotalCost).sum();
        long activeCount = all.stream().filter(r -> "ACTIVE".equalsIgnoreCase(r.getStatus())).count();
        return Map.of(
                "totalRentals", all.size(),
                "activeRentals", activeCount,
                "totalRevenue", revenue,
                "activePricingRule", pricingRule.getRuleName()
        );
    }
}
