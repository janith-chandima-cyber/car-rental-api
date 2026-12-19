package com.carrental.model;

public class SUV extends Vehicle {

    private boolean allWheelDrive;
    private static final double AWD_DAILY_SURCHARGE = 15.0;

    public SUV(String id, String brand, String model, double dailyRate, boolean allWheelDrive) {
        super(id, brand, model, dailyRate);
        this.allWheelDrive = allWheelDrive;
    }

    @Override
    public double calculateRentalCost(int days) {
        double baseCost = getDailyRate() * days;
        if (allWheelDrive) {
            return baseCost + (AWD_DAILY_SURCHARGE * days);
        }
        return baseCost;
    }

    public boolean isAllWheelDrive() {
        return allWheelDrive;
    }

    public void setAllWheelDrive(boolean allWheelDrive) {
        this.allWheelDrive = allWheelDrive;
    }
}
