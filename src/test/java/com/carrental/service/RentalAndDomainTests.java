package com.carrental.service;

import com.carrental.exception.ConflictException;
import com.carrental.exception.ResourceNotFoundException;
import com.carrental.model.*;
import com.carrental.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RentalAndDomainTests {
    @Mock InMemoryRentalRepository rentalRepo;
    @Mock InMemoryVehicleRepository vehicleRepo;
    @Mock InMemoryCustomerRepository customerRepo;
    PricingRule pricingRule = new StandardPricingRule();
    RentalService rentalService;
    LoyaltyService loyaltyService;

    @BeforeEach
    void setup() {
        rentalService = new RentalService(rentalRepo, vehicleRepo, customerRepo, pricingRule);
        loyaltyService = new LoyaltyService(customerRepo, rentalRepo);
    }

    @Test void carCostCalculation() { assertEquals(150.0, new Car("1","T","C",2024,50,"B-1",true,4).calculateRentalCost(3)); }
    @Test void vanCostCalculation() { assertEquals(190.0, new Van("2","T","H",2024,80,"B-1",true,1000).calculateRentalCost(2)); }
    @Test void evCostDiscountCalculation() { assertEquals(180.0, new ElectricVehicle("3","N","L",2024,100,"B-1",true,300).calculateRentalCost(2)); }
    @Test void weekendRuleAppliesSurcharge() {
        PricingRule wk = new WeekendPricingRule(0.20);
        assertEquals(120.0, wk.apply(100.0, LocalDate.of(2026,12,26), LocalDate.of(2026,12,28)), 0.01);
    }
    @Test void weekendRuleNoSurchargeOnWeekday() {
        PricingRule wk = new WeekendPricingRule(0.20);
        assertEquals(100.0, wk.apply(100.0, LocalDate.of(2026,12,21), LocalDate.of(2026,12,23)), 0.01);
    }
    @Test void createRentalSuccess() {
        when(customerRepo.existsById("C-1")).thenReturn(true);
        when(vehicleRepo.findById("V-1")).thenReturn(Optional.of(new Car("V-1","T","C",2024,50,"B-1",true,4)));
        when(rentalRepo.findByVehicleId("V-1")).thenReturn(List.of());
        when(rentalRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        Rental r = rentalService.createRental("C-1","V-1", LocalDate.of(2026,12,1), LocalDate.of(2026,12,4));
        assertEquals(150.0, r.getTotalCost());
    }
    @Test void createRentalMissingCustomerThrows404() {
        when(customerRepo.existsById("C-9")).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> rentalService.createRental("C-9","V-1", LocalDate.of(2026,12,1), LocalDate.of(2026,12,4)));
    }
    @Test void createRentalMissingVehicleThrows404() {
        when(customerRepo.existsById("C-1")).thenReturn(true);
        when(vehicleRepo.findById("V-9")).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> rentalService.createRental("C-1","V-9", LocalDate.of(2026,12,1), LocalDate.of(2026,12,4)));
    }
    @Test void createRentalInvalidDatesThrows400() {
        when(customerRepo.existsById("C-1")).thenReturn(true);
        when(vehicleRepo.findById("V-1")).thenReturn(Optional.of(new Car("V-1","T","C",2024,50,"B-1",true,4)));
        assertThrows(IllegalArgumentException.class, () -> rentalService.createRental("C-1","V-1", LocalDate.of(2026,12,5), LocalDate.of(2026,12,2)));
    }
    @Test void createRentalOverlapThrows409() {
        when(customerRepo.existsById("C-1")).thenReturn(true);
        when(vehicleRepo.findById("V-1")).thenReturn(Optional.of(new Car("V-1","T","C",2024,50,"B-1",true,4)));
        when(rentalRepo.findByVehicleId("V-1")).thenReturn(List.of(new Rental("R-1","C-2","V-1", LocalDate.of(2026,12,1), LocalDate.of(2026,12,5), 200)));
        assertThrows(ConflictException.class, () -> rentalService.createRental("C-1","V-1", LocalDate.of(2026,12,3), LocalDate.of(2026,12,7)));
    }
    @Test void returnVehicleSuccess() {
        Rental r = new Rental("R-1","C-1","V-1", LocalDate.of(2026,12,1), LocalDate.of(2026,12,3), 100);
        when(rentalRepo.findById("R-1")).thenReturn(Optional.of(r));
        when(rentalRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        assertEquals("RETURNED", rentalService.returnVehicle("R-1").getStatus());
    }
    @Test void loyaltyTierGold() {
        when(customerRepo.existsById("C-1")).thenReturn(true);
        when(rentalRepo.findByCustomerId("C-1")).thenReturn(List.of(new Rental("R-1","C-1","V-1", LocalDate.of(2026,12,1), LocalDate.of(2026,12,5), 600)));
        assertEquals("GOLD", loyaltyService.getCustomerLoyalty("C-1").get("loyaltyTier"));
    }
    @Test void loyaltyMissingCustomerThrows404() {
        when(customerRepo.existsById("C-9")).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> loyaltyService.getCustomerLoyalty("C-9"));
    }
    @Test void rentalSummaryCalculatesTotalRevenue() {
        when(rentalRepo.findAll()).thenReturn(List.of(
                new Rental("R-1","C-1","V-1", LocalDate.of(2026,12,1), LocalDate.of(2026,12,2), 100),
                new Rental("R-2","C-2","V-2", LocalDate.of(2026,12,3), LocalDate.of(2026,12,4), 200)
        ));
        assertEquals(300.0, rentalService.getSummary().get("totalRevenue"));
    }
}
