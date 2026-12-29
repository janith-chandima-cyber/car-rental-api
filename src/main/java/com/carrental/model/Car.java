package com.carrental.model;

public class Car extends Vehicle {
    private int doors;
    public Car() {}
    public Car(String id, String brand, String model, int year, double dailyRate, String branchId, boolean available, int doors) {
        super(id, brand, model, year, dailyRate, branchId, available);
        this.doors = doors;
    }
    @Override public double calculateRentalCost(int days) { return getDailyRate() * days; }
    @Override public String getType() { return "CAR"; }
    public int getDoors() { return doors; }
    public void setDoors(int doors) { this.doors = doors; }
}
