package com.VehicleTaxSystem.models;

public class Car extends Vehicle {

    private FuelType fuelType;
    private double co2;

    // Constructor
    public Car(String plateNumber, String maker, String model, FuelType fuelType, double co2) {
        super(plateNumber, maker, model);
        this.fuelType = fuelType;
        this.co2 = co2;
    }

    // Getters & Setters
    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }
    public double getCo2() { return co2; }
    public void setCo2(double co2) { this.co2 = co2; }

    // Tax calculation
    @Override
    public double calculateTax() {
        switch (fuelType) {
            case Petrol:
                return co2 * 1.4;
            case Diesel:
                return co2 * 1.8;
            case Hybrid:
                return co2 * 1.2;
            default:
                return 0;
        }
    }

    // Editing vehicle details
    @Override
    public void editVehicleDetails(Object... args) {
        if (args.length > 0 && args[0] instanceof FuelType ft) this.fuelType = ft;
        if (args.length > 1 && args[1] instanceof Double c) this.co2 = c;
    }

    @Override
    public String toString() {
        return "Car [" + getPlateNumber() + ", " + getMaker() + ", " + getModel() + ", " + fuelType + ", CO2=" + co2 + "]";
    }
}
