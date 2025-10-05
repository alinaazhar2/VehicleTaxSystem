package com.VehicleTaxSystem.models;

public class Motorcycle extends Vehicle {

    private double engineDisplacement;
    public Motorcycle(String plateNumber, String maker, String model, double engineDisplacement) {
        super(plateNumber, maker, model);
        this.engineDisplacement = engineDisplacement;
    }
    public double getEngineDisplacement() { return engineDisplacement; }
    public void setEngineDisplacement(double engineDisplacement) { this.engineDisplacement = engineDisplacement; }

    @Override
    public double calculateTax() {
        return engineDisplacement * 0.10;
    }

    @Override
    public void editVehicleDetails(Object... args) {
        if (args.length > 0 && args[0] instanceof Double ed) {
            this.engineDisplacement = ed;
        }
    }
    @Override
    public String toString() {
        return "Motorcycle [" + getPlateNumber() + ", " + getMaker() + ", " + getModel() + ", " + engineDisplacement + "cc]";
    }
}
