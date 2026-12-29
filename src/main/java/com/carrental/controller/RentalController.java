package com.carrental.controller;

import com.carrental.model.Rental;
import com.carrental.service.RentalService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping
    public ResponseEntity<Rental> createRental(
            @RequestParam String customerId,
            @RequestParam String vehicleId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        Rental rental = rentalService.createRental(customerId, vehicleId, startDate, endDate);
        return new ResponseEntity<>(rental, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<Rental> returnVehicle(@PathVariable String id) {
        return ResponseEntity.ok(rentalService.returnVehicle(id));
    }

    @GetMapping
    public ResponseEntity<List<Rental>> getAllRentals() {
        return ResponseEntity.ok(rentalService.getAllRentals());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rental> getRentalById(@PathVariable String id) {
        return ResponseEntity.ok(rentalService.getRentalById(id));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Rental>> getRentalsByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(rentalService.getRentalsByCustomer(customerId));
    }
}
