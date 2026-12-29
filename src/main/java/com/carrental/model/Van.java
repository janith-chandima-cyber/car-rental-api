package com.carrental.model;

public class Van extends Vehicle {
    private double cargoCapacityKg;
    public Van() {}
    public Van(String id, String brand, String model, int year, double dailyRate, String branchId, boolean available, double cargoCapacityKg) {
        super(id, brand, model, year, dailyRate, branchId, available);
        this.cargoCapacityKg = cargoCapacityKg;
    }
    @Override public double calculateRentalCost(int days) { return (getDailyRate() + 15.0) * days; }
    @Override public String getType() { return "VAN"; }
    public double getCargoCapacityKg() { return cargoCapacityKg; }
    public void setCargoCapacityKg(double cargoCapacityKg) { this.cargoCapacityKg = cargoCapacityKg; }
}
