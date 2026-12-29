package com.carrental.repository;

import com.carrental.model.Rental;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryRentalRepository implements CrudStore<Rental, String> {
    private final Map<String, Rental> store = new HashMap<>();
    @Override public Rental save(Rental r) { store.put(r.getId(), r); return r; }
    @Override public Optional<Rental> findById(String id) { return Optional.ofNullable(store.get(id)); }
    @Override public List<Rental> findAll() { return new ArrayList<>(store.values()); }
    @Override public void deleteById(String id) { store.remove(id); }
    @Override public boolean existsById(String id) { return store.containsKey(id); }
    public List<Rental> findByCustomerId(String customerId) {
        return store.values().stream().filter(r -> customerId.equals(r.getCustomerId())).collect(Collectors.toList());
    }
    public List<Rental> findByVehicleId(String vehicleId) {
        return store.values().stream().filter(r -> vehicleId.equals(r.getVehicleId())).collect(Collectors.toList());
    }
}
