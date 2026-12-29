package com.carrental.controller;

import com.carrental.model.*;
import com.carrental.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleService service;
    public VehicleController(VehicleService service) { this.service = service; }

    @Operation(summary = "Create a new Car")
    @PostMapping("/cars")
    public ResponseEntity<Vehicle> addCar(@RequestBody Car car) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(car)); }

    @Operation(summary = "Create a new Van")
    @PostMapping("/vans")
    public ResponseEntity<Vehicle> addVan(@RequestBody Van van) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(van)); }

    @Operation(summary = "Create a new Electric Vehicle")
    @PostMapping("/evs")
    public ResponseEntity<Vehicle> addEv(@RequestBody ElectricVehicle ev) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(ev)); }

    @Operation(summary = "List or search vehicles by type")
    @GetMapping
    public ResponseEntity<List<Vehicle>> list(@RequestParam(required = false) String type) {
        return ResponseEntity.ok(type == null ? service.getAll() : service.searchByType(type));
    }

    @Operation(summary = "Get vehicle by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> get(@PathVariable String id) { return ResponseEntity.ok(service.getById(id)); }

    @Operation(summary = "Update a Car")
    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> update(@PathVariable String id, @RequestBody Car updated) { return ResponseEntity.ok(service.update(id, updated)); }

    @Operation(summary = "Delete vehicle by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
