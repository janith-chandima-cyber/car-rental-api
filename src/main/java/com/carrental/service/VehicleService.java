package com.carrental.service;

import com.carrental.exception.ResourceNotFoundException;
import com.carrental.model.Vehicle;
import com.carrental.repository.InMemoryVehicleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {
    private final InMemoryVehicleRepository vehicleRepo;
    public VehicleService(InMemoryVehicleRepository vehicleRepo) { this.vehicleRepo = vehicleRepo; }

    public Vehicle create(Vehicle v) {
        if (v.getDailyRate() <= 0) throw new IllegalArgumentException("Daily rate must be positive");
        return vehicleRepo.save(v);
    }
    public Vehicle getById(String id) {
        return vehicleRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Vehicle not found: " + id));
    }
    public List<Vehicle> getAll() { return vehicleRepo.findAll(); }
    public List<Vehicle> searchByType(String type) { return vehicleRepo.findByType(type); }
    public List<Vehicle> getByBranch(String branchId) { return vehicleRepo.findByBranchId(branchId); }
    public Vehicle update(String id, Vehicle updated) {
        Vehicle existing = getById(id);
        if (updated.getDailyRate() <= 0) throw new IllegalArgumentException("Daily rate must be positive");
        existing.setBrand(updated.getBrand());
        existing.setModel(updated.getModel());
        existing.setYear(updated.getYear());
        existing.setDailyRate(updated.getDailyRate());
        existing.setBranchId(updated.getBranchId());
        existing.setAvailable(updated.isAvailable());
        return vehicleRepo.save(existing);
    }
    public void delete(String id) {
        if (!vehicleRepo.existsById(id)) throw new ResourceNotFoundException("Vehicle not found: " + id);
        vehicleRepo.deleteById(id);
    }
}
