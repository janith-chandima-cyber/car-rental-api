package com.carrental.controller;

import com.carrental.model.Car;
import com.carrental.model.SUV;
import com.carrental.model.Van;
import com.carrental.model.Vehicle;
import com.carrental.service.VehicleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping("/cars")
    public ResponseEntity<Vehicle> addCar(@RequestBody Car car) {
        return new ResponseEntity<>(vehicleService.addVehicle(car), HttpStatus.CREATED);
    }

    @PostMapping("/suvs")
    public ResponseEntity<Vehicle> addSuv(@RequestBody SUV suv) {
        return new ResponseEntity<>(vehicleService.addVehicle(suv), HttpStatus.CREATED);
    }

    @PostMapping("/vans")
    public ResponseEntity<Vehicle> addVan(@RequestBody Van van) {
        return new ResponseEntity<>(vehicleService.addVehicle(van), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/available")
    public ResponseEntity<List<Vehicle>> getAvailableVehicles() {
        return ResponseEntity.ok(vehicleService.getAvailableVehicles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable String id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    @GetMapping("/{id}/cost")
    public ResponseEntity> calculateCost(
            @PathVariable String id,
            @RequestParam int days) {
        double cost = vehicleService.calculateRentalCost(id, days);
        return ResponseEntity.ok(Map.of(
                "vehicleId", id,
                "days", days,
                "estimatedCost", cost
        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable String id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
}
