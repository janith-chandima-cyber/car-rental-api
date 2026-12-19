package com.carrental.model;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String id, String brand, String model, double dailyRate, int numberOfDoors) {
        super(id, brand, model, dailyRate);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateRentalCost(int days) {
        return getDailyRate() * days;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }
}
