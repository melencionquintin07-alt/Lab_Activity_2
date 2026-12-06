package app;

import contracts.Serviceable;
import devices.Printer;
import vehicles.Vehicle;
import vehicles.car;
import vehicles.motorcycle;
import vehicles.truck;

import java.util.ArrayList;

public class Main {

   
    public static void inspect(Vehicle vehicle) {

        vehicle.displayInfo();

        System.out.println("Age: " + vehicle.calculateAge() + " years");
        System.out.println("Vintage: " + vehicle.isVintage());

        System.out.println();
    }

    public static void performService(Serviceable item) {
        item.service();
    }

    public static void main(String[] args) {

        
        System.out.println("---- Part A: One variable, many forms ----");

        Vehicle ride;

        ride = new car("Toyota", "Corolla", 2020, 4);
        inspect(ride);

        ride = new motorcycle("Yamaha", "Aerox", 2026, "Manual");
        inspect(ride);

        ride = new truck("Hino", "300", 2019, 6);
        inspect(ride);

        System.out.println("---- Part B: The garage ----");

        ArrayList<Vehicle> garage = new ArrayList<>();

        garage.add(new car("Toyota", "Corolla", 2020, 4));
        garage.add(new car("BMW", "iX5", 2026, 5));
        garage.add(new motorcycle("Yamaha", "Aerox", 2020, "Manual"));
        garage.add(new truck("Hino", "300", 2019, 6));

        for (Vehicle vehicle : garage) {
            inspect(vehicle);
        }

        
        System.out.println("---- Part C: Year validation ----");

        Vehicle testVehicle =
            new motorcycle("Test", "Prototype", 1700, "Manual");

        inspect(testVehicle);

        System.out.println("---- Part D: Interface ----");

        car myCar = new car("Toyota", "Corolla", 2020, 4);
        motorcycle myMotor = new motorcycle("Yamaha", "Aerox", 2020, "Manual");
        truck myTruck = new truck("Hino", "300", 2019, 6);
        Printer printer = new Printer();

        Serviceable[] serviceItems = { myCar, myMotor, myTruck, printer };

        for (Serviceable item : serviceItems) {
            performService(item);
        }
    }
}
