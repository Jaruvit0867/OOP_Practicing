package SmartParking;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        //Create Manager
        ParkingManager manager = new ParkingManager();

        //Create Vehicle
        Motorcycle m1 = null;
        Car c1 = null;
        Car c2 = null;
        ElectricCar ec1 = null;

        Car c3 = null;

        System.out.println("=== Create Vehicle ===");
        try {
            m1 = new Motorcycle("M001", "Korn", 17);
            System.out.println("Created :" + m1.getInfo());
            c1 = new Car("C001", "Pom", 13);
            System.out.println("Created :" + c1.getInfo());
            c2 = new Car("C002", "Chom", 14);
            System.out.println("Created :" + c2.getInfo());
            ec1 = new ElectricCar("EC001", "Kom", 13);
            System.out.println("Created :" + ec1.getInfo());
            c3 = new Car("","Nom",12);
            System.out.println("Create Vehicle Success");
        } catch (InvalidVehicleDataException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success\n");
        }

        System.out.println("=== Add Vechicle ===");
        try {
            manager.addVehicle(m1);
            System.out.println("Added: " + m1.getInfo());
            manager.addVehicle(c1);
            System.out.println("Added: " + c1.getInfo());
            manager.addVehicle(c2);
            System.out.println("Added: " + c2.getInfo());
            manager.addVehicle(ec1);
            System.out.println("Added: " + ec1.getInfo());

            manager.addVehicle(m1);
            System.out.println("Added: " + m1.getInfo());
        } catch (InvalidVehicleDataException | ParkingException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success\n");
        }

        System.out.println("=== Reserve Slot ===");
        try {
            manager.reservedSlot("C001", "A12"); 
            System.out.println(String.format("[C001] reserved slot A12"));
            manager.reservedSlot("EC001", "B01"); 
            System.out.println(String.format("[EC001] reserved slot B01"));
            manager.reservedSlot("EC001", "B01"); 
            System.out.println(String.format("[EC001] reserved slot B01"));
        } catch (InvalidVehicleDataException | ParkingException e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Operate Success\n");
        }

        System.out.println("=== Charging ===");
        ec1.startCharging();
        System.out.println(String.format("[%s] stated charging\n", ec1.getLicensePlate()));

        System.out.println("=== Statistics ===");
        Map<String, Integer> carType = manager.countByType();
        System.out.println("Vehicle counts: " + carType);
        List<Vehicle> elecTric = manager.getElectricVehicles();
        for (Vehicle v : elecTric) {
            System.out.println("Electirc vehicle: " + v.getLicensePlate());
        }
        System.out.println("Total fees at (21:00): " + manager.getTotalFees(21) + "THB");
        

        System.out.println("\n=== Checkout ===");
        System.out.println("EC001");
        System.out.println("Parking fee: " + manager.checkout("EC001", 22) + "THB");
        System.out.println("C001");
        System.out.println("Parking fee: " + manager.checkout("C001", 22) + "THB");
        System.out.println("M001");
        System.out.println("Parking fee: " + manager.checkout("M001", 22) + "THB\n");

        
    }
}
