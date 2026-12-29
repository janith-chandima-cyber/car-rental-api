package com.carrental.repository;

import com.carrental.model.Vehicle;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryVehicleRepository implements CrudStore<Vehicle, String> {
    private final Map<String, Vehicle> store = new HashMap<>();
    @Override public Vehicle save(Vehicle v) { store.put(v.getId(), v); return v; }
    @Override public Optional<Vehicle> findById(String id) { return Optional.ofNullable(store.get(id)); }
    @Override public List<Vehicle> findAll() { return new ArrayList<>(store.values()); }
    @Override public void deleteById(String id) { store.remove(id); }
    @Override public boolean existsById(String id) { return store.containsKey(id); }
    public List<Vehicle> findByBranchId(String branchId) {
        return store.values().stream().filter(v -> branchId.equals(v.getBranchId())).collect(Collectors.toList());
    }
    public List<Vehicle> findByType(String type) {
        return store.values().stream().filter(v -> v.getType().equalsIgnoreCase(type)).collect(Collectors.toList());
    }
}
