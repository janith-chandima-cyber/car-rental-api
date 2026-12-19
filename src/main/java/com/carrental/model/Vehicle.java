package com.carrental.model;

public abstract class Vehicle extends BaseEntity {

    private String brand;
    private String model;
    private double dailyRate;
    private boolean available;

    public Vehicle(String id, String brand, String model, double dailyRate) {
        super(id);
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
        this.available = true;
    }

    // Subclasses walin override karanna ona abstract method eka (Polymorphism)
    public abstract double calculateRentalCost(int days);

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
