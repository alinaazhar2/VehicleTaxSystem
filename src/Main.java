
import com.VehicleTaxSystem.models.*;
import com.VehicleTaxSystem.services.VehicleRegistration;

import java.util.*;

public class Main {

    public static void main(String[] args) {


        VehicleRegistration r = new VehicleRegistration(new ArrayList<>(),new ArrayList<>());
        // Adding person
        r.addPerson(new Person("l12345","Smith","Brown","Street 20,sector A"));
        r.addPerson(new Person("l02285","Marie","John","Street 10,sector C"));
        r.addPerson(new Person("l34087","Anna","Joe","Street 19,sector F"));


        // Adding Vehicles
        r.addVehicle(new Car("ABC152","Honda","City",FuelType.Petrol,100));
        r.addVehicle(new Car("XYX002","Honda","Civic",FuelType.Hybrid,120));
        r.addVehicle(new Motorcycle("AAA909","Honda","Yamaha",300));

        //Vehicles assigned to owners
        r.searchPerson("l12345").addVehicle(r.searchVehicle("AAA909"));
        r.searchPerson("l02285").addVehicle(r.searchVehicle("XYX002"));

        // Edit Vehicle
        r.editVehicle("ABC152","Diesel",150);

        //Transferring vehicle from Smith to Anna
        r.transferVehicle("AAA909","l34087");

        //Annual Tax report
        r.generateAnnualTaxReport();



    }
}
