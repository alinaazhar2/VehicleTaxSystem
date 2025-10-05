package com.VehicleTaxSystem.models;

public abstract class Vehicle implements CalculatingTax, EditVehicleDetails {

    private String plateNumber;
    private String maker;
    private String model;
    private Person owner;

    public Vehicle(String plateNumber, String maker, String model) {
        this.plateNumber = plateNumber;
        this.maker = maker;
        this.model = model;
        this.owner = null; // owner can be set later
    }

    public String getPlateNumber() { return plateNumber; }
    public String getMaker() { return maker; }
    public String getModel() { return model; }
    public Person getOwner() { return owner; }

    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public void setMaker(String maker) { this.maker = maker; }
    public void setModel(String model) { this.model = model; }
    public void setOwner(Person owner) { this.owner = owner; }

    public abstract double calculateTax();
    public abstract void editVehicleDetails(Object... args);

    @Override
    public String toString() {
        return maker + " " + model + " [" + plateNumber + "]";
    }
}
