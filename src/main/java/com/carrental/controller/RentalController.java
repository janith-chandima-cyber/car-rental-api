package com.carrental.controller;

import com.carrental.model.Rental;
import com.carrental.service.RentalService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {
    private final RentalService service;
    public RentalController(RentalService service) { this.service = service; }

    @Operation(summary = "Rent a vehicle for a date range")
    @PostMapping
    public ResponseEntity<Rental> create(
            @RequestParam String customerId,
            @RequestParam String vehicleId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createRental(customerId, vehicleId, startDate, endDate));
    }

    @Operation(summary = "Return a rented vehicle")
    @PutMapping("/{id}/return")
    public ResponseEntity<Rental> returnVehicle(@PathVariable String id) {
        return ResponseEntity.ok(service.returnVehicle(id));
    }

    @Operation(summary = "List all rentals")
    @GetMapping
    public ResponseEntity<List<Rental>> list() {
        return ResponseEntity.ok(service.getAll());
    }

    @Operation(summary = "Get rental by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Rental> get(@PathVariable String id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @Operation(summary = "Get rental summary statistics")
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> summary() {
        return ResponseEntity.ok(service.getSummary());
    }
}