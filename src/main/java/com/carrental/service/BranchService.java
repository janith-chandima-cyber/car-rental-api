package com.carrental.service;

import com.carrental.exception.ResourceNotFoundException;
import com.carrental.model.Branch;
import com.carrental.repository.InMemoryBranchRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BranchService {
    private final InMemoryBranchRepository branchRepo;
    public BranchService(InMemoryBranchRepository branchRepo) { this.branchRepo = branchRepo; }

    public Branch create(Branch b) {
        if (b.getName() == null || b.getName().isBlank()) throw new IllegalArgumentException("Branch name required");
        return branchRepo.save(b);
    }
    public Branch getById(String id) {
        return branchRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Branch not found: " + id));
    }
    public List<Branch> getAll() { return branchRepo.findAll(); }
    public Branch update(String id, Branch updated) {
        Branch existing = getById(id);
        existing.setName(updated.getName());
        existing.setCity(updated.getCity());
        existing.setAddress(updated.getAddress());
        return branchRepo.save(existing);
    }
    public void delete(String id) {
        if (!branchRepo.existsById(id)) throw new ResourceNotFoundException("Branch not found: " + id);
        branchRepo.deleteById(id);
    }
}
