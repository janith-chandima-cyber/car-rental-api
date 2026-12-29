package com.carrental.config;

import com.carrental.model.*;
import com.carrental.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {
    private final InMemoryBranchRepository branchRepo;
    private final InMemoryVehicleRepository vehicleRepo;
    private final InMemoryCustomerRepository customerRepo;
    private final InMemoryRentalRepository rentalRepo;

    public DataInitializer(InMemoryBranchRepository branchRepo, InMemoryVehicleRepository vehicleRepo,
                           InMemoryCustomerRepository customerRepo, InMemoryRentalRepository rentalRepo) {
        this.branchRepo = branchRepo;
        this.vehicleRepo = vehicleRepo;
        this.customerRepo = customerRepo;
        this.rentalRepo = rentalRepo;
    }

    @Override
    public void run(String... args) {
        // 5 Branches
        branchRepo.save(new Branch("B-1", "Colombo Central", "Colombo", "10 Galle Rd"));
        branchRepo.save(new Branch("B-2", "Kandy City", "Kandy", "25 Peradeniya Rd"));
        branchRepo.save(new Branch("B-3", "Galle Fort", "Galle", "8 Lighthouse St"));
        branchRepo.save(new Branch("B-4", "Negombo Airport", "Negombo", "100 Airport Rd"));
        branchRepo.save(new Branch("B-5", "Jaffna Town", "Jaffna", "14 Hospital Rd"));

        // 5 Vehicles (Car, Van, ElectricVehicle)
        vehicleRepo.save(new Car("V-101", "Toyota", "Corolla", 2023, 50.0, "B-1", true, 4));
        vehicleRepo.save(new Car("V-102", "Honda", "Civic", 2024, 60.0, "B-1", true, 4));
        vehicleRepo.save(new Van("V-103", "Toyota", "HiAce", 2022, 80.0, "B-2", true, 1200.0));
        vehicleRepo.save(new ElectricVehicle("V-104", "Nissan", "Leaf", 2024, 70.0, "B-3", true, 300));
        vehicleRepo.save(new ElectricVehicle("V-105", "Tesla", "Model 3", 2025, 110.0, "B-4", true, 450));

        // 5 Customers
        customerRepo.save(new Customer("C-101", "Kasun Perera", "kasun@example.com", "0771111111", "DL-101"));
        customerRepo.save(new Customer("C-102", "Nimali Silva", "nimali@example.com", "0772222222", "DL-102"));
        customerRepo.save(new Customer("C-103", "Ruwan Fernando", "ruwan@example.com", "0773333333", "DL-103"));
        customerRepo.save(new Customer("C-104", "Amaya Jayasinghe", "amaya@example.com", "0774444444", "DL-104"));
        customerRepo.save(new Customer("C-105", "Tharindu Bandara", "tharindu@example.com", "0775555555", "DL-105"));

        // 5 Rentals
        rentalRepo.save(new Rental("R-101", "C-101", "V-101", LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 4), 150.0));
        rentalRepo.save(new Rental("R-102", "C-102", "V-102", LocalDate.of(2026, 12, 5), LocalDate.of(2026, 12, 8), 180.0));
        rentalRepo.save(new Rental("R-103", "C-103", "V-103", LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 12), 190.0));
        rentalRepo.save(new Rental("R-104", "C-104", "V-104", LocalDate.of(2026, 12, 15), LocalDate.of(2026, 12, 20), 315.0));
        rentalRepo.save(new Rental("R-105", "C-105", "V-105", LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23), 198.0));
    }
}
