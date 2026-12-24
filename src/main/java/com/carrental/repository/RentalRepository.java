package com.carrental.repository;

import com.carrental.model.Rental;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class RentalRepository {

    private final Map<String, Rental> rentals = new HashMap<>();

    public Rental save(Rental rental) {
        rentals.put(rental.getId(), rental);
        return rental;
    }

    public Optional<Rental> findById(String id) {
        return Optional.ofNullable(rentals.get(id));
    }

    public List<Rental> findAll() {
        return new ArrayList<>(rentals.values());
    }

    public List<Rental> findByCustomerId(String customerId) {
        return rentals.values().stream()
                .filter(r -> r.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    public List<Rental> findByVehicleId(String vehicleId) {
        return rentals.values().stream()
                .filter(r -> r.getVehicleId().equals(vehicleId))
                .collect(Collectors.toList());
    }

    public List<Rental> findByStatus(String status) {
        return rentals.values().stream()
                .filter(r -> r.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    public void deleteById(String id) {
        rentals.remove(id);
    }

    public boolean existsById(String id) {
        return rentals.containsKey(id);
    }
}
