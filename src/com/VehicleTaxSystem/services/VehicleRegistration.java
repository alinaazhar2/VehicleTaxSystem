package com.VehicleTaxSystem.services;

import com.VehicleTaxSystem.models.Person;
import com.VehicleTaxSystem.models.Vehicle;

import java.util.*;

public class VehicleRegistration {

    private List<Vehicle> vehicles;
    private List<Person> persons;

    public VehicleRegistration(List<Vehicle> vehicles, List<Person> persons) {
        this.vehicles = vehicles != null ? vehicles : new ArrayList<>();
        this.persons = persons != null ? persons : new ArrayList<>();
    }

    public VehicleRegistration() {
        this.vehicles = new ArrayList<>();
        this.persons = new ArrayList<>();
    }

    public void addPerson(Person person) {
        if (person != null) {
            persons.add(person);
        }
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null) {
            vehicles.add(vehicle);
        }
    }

    public Person searchPerson(String licenseNumber) {
        for (Person p : persons) {
            if (p.getLicenseNumber().equals(licenseNumber)) {
                return p;
            }
        }
        return null;
    }

    public Vehicle searchVehicle(String plateNumber) {
        for (Vehicle v : vehicles) {
            if (v.getPlateNumber().equals(plateNumber)) {
                return v;
            }
        }
        return null;
    }

    public boolean editPerson(String licenseNumber, String name, String surname, String address) {
        Person p = searchPerson(licenseNumber);
        if (p != null) {
            p.editDetails(name, surname, address);
            return true;
        }
        return false;
    }

    public boolean editVehicle(String plateNumber, Object... args) {
        Vehicle v = searchVehicle(plateNumber);
        if (v != null) {
            v.editVehicleDetails(args);
            return true;
        }
        return false;
    }

    public boolean deletePerson(String licenseNumber) {
        Person p = searchPerson(licenseNumber);
        if (p != null) {
            // Remove ownership from all vehicles
            for (Vehicle v : new ArrayList<>(p.getVehicles())) {
                v.setOwner(null);
                p.removeVehicle(v);
            }
            persons.remove(p);
            return true;
        }
        return false;
    }

    public boolean deleteVehicle(String plateNumber) {
        Vehicle v = searchVehicle(plateNumber);
        if (v != null) {
            if (v.getOwner() != null) {
                v.getOwner().removeVehicle(v);
            }
            vehicles.remove(v);
            return true;
        }
        return false;
    }

    public boolean transferVehicle(String plateNumber, String newOwnerLicense) {
        Vehicle vehicle = searchVehicle(plateNumber);
        Person newOwner = searchPerson(newOwnerLicense);
        if (vehicle != null && newOwner != null) {
            Person prevOwner = vehicle.getOwner();
            if (prevOwner != null) {
                prevOwner.removeVehicle(vehicle);
            }
            newOwner.addVehicle(vehicle);
            return true;
        }
        return false;
    }

    public void generateAnnualTaxReport() {
        System.out.println("Annual Tax Report");
        for (Person person : persons) {
            double total = 0;
            System.out.println("Owner: " + person.getFullName() + " (License: " + person.getLicenseNumber() + ")");
            if (person.getVehicles().isEmpty()) {
                System.out.println("No vehicles owned");
            } else {
                for (Vehicle v : person.getVehicles()) {
                    double tax = v.calculateTax();
                    total += tax;
                    System.out.println("   " + v + " => Tax: €" + tax);
                }
            }
            System.out.println("Total Taxes for Owner: €" + total);
        }

        System.out.println("Vehicles without owners");
        for (Vehicle v : vehicles) {
            if (v.getOwner() == null) {
                System.out.println("   " + v);
            }
        }
    }
}
