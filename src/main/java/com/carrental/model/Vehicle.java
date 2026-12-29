package com.carrental.model;

public abstract class Vehicle extends BaseEntity {
    private String brand;
    private String model;
    private int year;
    private double dailyRate;
    private String branchId;
    private boolean available = true;

    public Vehicle() {}
    public Vehicle(String id, String brand, String model, int year, double dailyRate, String branchId, boolean available) {
        super(id);
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.dailyRate = dailyRate;
        this.branchId = branchId;
        this.available = available;
    }

    public abstract double calculateRentalCost(int days);
    public abstract String getType();

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public double getDailyRate() { return dailyRate; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }
    public String getBranchId() { return branchId; }
    public void setBranchId(String branchId) { this.branchId = branchId; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
