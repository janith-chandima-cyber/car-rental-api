package com.carrental.repository;

import com.carrental.model.Customer;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class InMemoryCustomerRepository implements CrudStore<Customer, String> {
    private final Map<String, Customer> store = new HashMap<>();
    @Override public Customer save(Customer c) { store.put(c.getId(), c); return c; }
    @Override public Optional<Customer> findById(String id) { return Optional.ofNullable(store.get(id)); }
    @Override public List<Customer> findAll() { return new ArrayList<>(store.values()); }
    @Override public void deleteById(String id) { store.remove(id); }
    @Override public boolean existsById(String id) { return store.containsKey(id); }
    public Optional<Customer> findByEmail(String email) {
        return store.values().stream().filter(c -> c.getEmail().equalsIgnoreCase(email)).findFirst();
    }
}
