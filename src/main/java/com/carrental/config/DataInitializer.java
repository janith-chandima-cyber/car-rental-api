package com.carrental.config;

import com.carrental.model.Car;
import com.carrental.model.Customer;
import com.carrental.model.SUV;
import com.carrental.model.Van;
import com.carrental.repository.CustomerRepository;
import com.carrental.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final VehicleRepository vehicleRepository;
    private final CustomerRepository customerRepository;

    public DataInitializer(VehicleRepository vehicleRepository, CustomerRepository customerRepository) {
        this.vehicleRepository = vehicleRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        // Sample Vehicles (Polymorphism: Car, SUV, Van)
        vehicleRepository.save(new Car("V-101", "Toyota", "Corolla", 2023, 50.0, 4, true));
        vehicleRepository.save(new SUV("V-102", "Mitsubishi", "Montero", 2024, 85.0, 7, true));
        vehicleRepository.save(new Van("V-103", "Toyota", "HiAce", 2022, 70.0, 1200.0, true));

        // Sample Customers
        customerRepository.save(new Customer("C-101", "Kasun Perera", "kasun@example.com", "0771234567", "DL-98765"));
        customerRepository.save(new Customer("C-102", "Nimali Silva", "nimali@example.com", "0719876543", "DL-54321"));

        System.out.println("Sample vehicles and customers loaded successfully!");
    }
}
