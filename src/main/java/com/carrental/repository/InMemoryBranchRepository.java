package com.carrental.repository;

import com.carrental.model.Branch;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class InMemoryBranchRepository implements CrudStore<Branch, String> {
    private final Map<String, Branch> store = new HashMap<>();
    @Override public Branch save(Branch b) { store.put(b.getId(), b); return b; }
    @Override public Optional<Branch> findById(String id) { return Optional.ofNullable(store.get(id)); }
    @Override public List<Branch> findAll() { return new ArrayList<>(store.values()); }
    @Override public void deleteById(String id) { store.remove(id); }
    @Override public boolean existsById(String id) { return store.containsKey(id); }
}
