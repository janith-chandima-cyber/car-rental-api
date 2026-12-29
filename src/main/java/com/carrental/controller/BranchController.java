package com.carrental.controller;

import com.carrental.model.Branch;
import com.carrental.model.Vehicle;
import com.carrental.service.BranchService;
import com.carrental.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {
    private final BranchService branchService;
    private final VehicleService vehicleService;
    public BranchController(BranchService branchService, VehicleService vehicleService) {
        this.branchService = branchService;
        this.vehicleService = vehicleService;
    }

    @Operation(summary = "Create a branch")
    @PostMapping
    public ResponseEntity<Branch> create(@RequestBody Branch b) { return ResponseEntity.status(HttpStatus.CREATED).body(branchService.create(b)); }

    @Operation(summary = "List all branches")
    @GetMapping
    public ResponseEntity<List<Branch>> list() { return ResponseEntity.ok(branchService.getAll()); }

    @Operation(summary = "Get branch by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Branch> get(@PathVariable String id) { return ResponseEntity.ok(branchService.getById(id)); }

    @Operation(summary = "Get all vehicles at a branch (One-to-Many)")
    @GetMapping("/{id}/vehicles")
    public ResponseEntity<List<Vehicle>> vehicles(@PathVariable String id) {
        branchService.getById(id);
        return ResponseEntity.ok(vehicleService.getByBranch(id));
    }

    @Operation(summary = "Update a branch")
    @PutMapping("/{id}")
    public ResponseEntity<Branch> update(@PathVariable String id, @RequestBody Branch b) { return ResponseEntity.ok(branchService.update(id, b)); }

    @Operation(summary = "Delete a branch")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) { branchService.delete(id); return ResponseEntity.noContent().build(); }
}
