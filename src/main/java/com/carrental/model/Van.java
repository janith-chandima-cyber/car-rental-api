package com.carrental.model;

public class Van extends Vehicle {

    private double cargoCapacityKg;
    private static final double HEAVY_CARGO_THRESHOLD = 1000.0;
    private static final double HEAVY_CARGO_DAILY_SURCHARGE = 20.0;

    public Van(String id, String brand, String model, double dailyRate, double cargoCapacityKg) {
        super(id, brand, model, dailyRate);
        this.cargoCapacityKg = cargoCapacityKg;
    }

    @Override
    public double calculateRentalCost(int days) {
        double baseCost = getDailyRate() * days;
        if (cargoCapacityKg > HEAVY_CARGO_THRESHOLD) {
            return baseCost + (HEAVY_CARGO_DAILY_SURCHARGE * days);
        }
        return baseCost;
    }

    public double getCargoCapacityKg() {
        return cargoCapacityKg;
    }

    public void setCargoCapacityKg(double cargoCapacityKg) {
        this.cargoCapacityKg = cargoCapacityKg;
    }
}
