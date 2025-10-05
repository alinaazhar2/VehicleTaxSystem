package com.VehicleTaxSystem.models;

import java.util.*;

public class Person {
    private String licenseNumber;
    private String name;
    private String surname;
    private String address;
    private List<Vehicle> vehicles;

    public Person(String licenseNumber, String name, String surname, String address) {
        this.licenseNumber = licenseNumber;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.vehicles = new ArrayList<>();
    }

    public String getLicenseNumber() { return licenseNumber; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getAddress() { return address; }
    public List<Vehicle> getVehicles() { return vehicles; }

    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public void setName(String name) { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setAddress(String address) { this.address = address; }

    public String getFullName() {
        return name + " " + surname;
    }

    //Add vehicle (link to owner)
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        vehicle.setOwner(this);
    }

    //Remove Vehicle from ownership of person
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
        vehicle.setOwner(null);
    }

    //edit person details
    public void editDetails(String name, String surname, String address) {
        if (name != null && !name.isEmpty()) this.name = name;
        if (surname != null && !surname.isEmpty()) this.surname = surname;
        if (address != null && !address.isEmpty()) this.address = address;
    }

    @Override
    public String toString() {
        return "Person{" +
                "LicenseNumber='" + licenseNumber + '\'' +
                ", Name='" + name + '\'' +
                ", Surname='" + surname + '\'' +
                ", Address='" + address + '\'' +
                ", VehiclesOwned=" + vehicles.size() +
                '}';
    }
}
