package com.carrental.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental extends BaseEntity {

    private String customerId;
    private String vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;
    private String status; // ACTIVE, RETURNED, CANCELLED

    public Rental(String id, String customerId, String vehicleId, LocalDate startDate, LocalDate endDate, double totalCost) {
        super(id);
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = totalCost;
        this.status = "ACTIVE";
    }

    public long getRentalDays() {
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        return Math.max(days, 1);
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
