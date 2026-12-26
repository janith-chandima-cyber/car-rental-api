package com.carrental.service;

import com.carrental.exception.VehicleNotFoundException;
import com.carrental.exception.VehicleUnavailableException;
import com.carrental.model.Rental;
import com.carrental.model.Vehicle;
import com.carrental.repository.CustomerRepository;
import com.carrental.repository.RentalRepository;
import com.carrental.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final VehicleRepository vehicleRepository;
    private final CustomerRepository customerRepository;

    public RentalService(RentalRepository rentalRepository,
                         VehicleRepository vehicleRepository,
                         CustomerRepository customerRepository) {
        this.rentalRepository = rentalRepository;
        this.vehicleRepository = vehicleRepository;
        this.customerRepository = customerRepository;
    }

    public Rental createRental(String customerId, String vehicleId, LocalDate startDate, LocalDate endDate) {
        if (!customerRepository.existsById(customerId)) {
            throw new IllegalArgumentException("Customer not found with id: " + customerId);
        }

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new VehicleNotFoundException("Vehicle not found with id: " + vehicleId));

        if (!vehicle.isAvailable()) {
            throw new VehicleUnavailableException("Vehicle is currently unavailable: " + vehicleId);
        }

        long days = ChronoUnit.DAYS.between(startDate, endDate);
        if (days < 0) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
        int billableDays = (int) Math.max(days, 1);

        double totalCost = vehicle.calculateRentalCost(billableDays);
        String rentalId = "R-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Rental rental = new Rental(rentalId, customerId, vehicleId, startDate, endDate, totalCost);
        vehicle.setAvailable(false);

        vehicleRepository.save(vehicle);
        return rentalRepository.save(rental);
    }

    public Rental returnVehicle(String rentalId) {
        Rental rental = getRentalById(rentalId);

        if (!"ACTIVE".equalsIgnoreCase(rental.getStatus())) {
            throw new IllegalStateException("Rental is not active: " + rentalId);
        }

        Vehicle vehicle = vehicleRepository.findById(rental.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException("Vehicle not found with id: " + rental.getVehicleId()));

        rental.setStatus("RETURNED");
        vehicle.setAvailable(true);

        vehicleRepository.save(vehicle);
        return rentalRepository.save(rental);
    }

    public Rental getRentalById(String id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rental not found with id: " + id));
    }

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    public List<Rental> getRentalsByCustomer(String customerId) {
        return rentalRepository.findByCustomerId(customerId);
    }
}
