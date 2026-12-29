package com.carrental.model;

public class ElectricVehicle extends Vehicle {
    private int batteryRangeKm;
    public ElectricVehicle() {}
    public ElectricVehicle(String id, String brand, String model, int year, double dailyRate, String branchId, boolean available, int batteryRangeKm) {
        super(id, brand, model, year, dailyRate, branchId, available);
        this.batteryRangeKm = batteryRangeKm;
    }
    @Override public double calculateRentalCost(int days) { return (getDailyRate() * 0.90) * days; }
    @Override public String getType() { return "EV"; }
    public int getBatteryRangeKm() { return batteryRangeKm; }
    public void setBatteryRangeKm(int batteryRangeKm) { this.batteryRangeKm = batteryRangeKm; }
}
