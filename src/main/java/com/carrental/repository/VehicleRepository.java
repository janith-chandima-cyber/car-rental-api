package com.carrental.repository;

import com.carrental.model.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class VehicleRepository {

    private final Map<String, Vehicle> vehicles = new HashMap<>();

    public Vehicle save(Vehicle vehicle) {
        vehicles.put(vehicle.getId(), vehicle);
        return vehicle;
    }

    public Optional<Vehicle> findById(String id) {
        return Optional.ofNullable(vehicles.get(id));
    }

    public List<Vehicle> findAll() {
        return new ArrayList<>(vehicles.values());
    }

    public List<Vehicle> findAvailable() {
        return vehicles.values().stream()
                .filter(Vehicle::isAvailable)
                .collect(Collectors.toList());
    }

    public void deleteById(String id) {
        vehicles.remove(id);
    }

    public boolean existsById(String id) {
        return vehicles.containsKey(id);
    }
}
