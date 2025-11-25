//import java.util.ArrayList;
//import java.util.List;
//
//interface DriveStrategy {
//    void drive();
//}
//
//class NoramlDriveStrategy implements DriveStrategy {
//    public void drive() {
//        System.out.println("Noraml Drive");
//    }
//}
//
//class SportDriveStrategy implements DriveStrategy {
//    public void drive() {
//        System.out.println("Sport Drive");
//    }
//}
//
//class Vehicle implements DriveStrategy {
//    DriveStrategy driveStrategy;
//
//    public Vehicle(DriveStrategy driveStrategy) {
//        this.driveStrategy = driveStrategy;
//    }
//
//    @Override
//    public void drive() {
//        this.driveStrategy.drive();
//    }
//}
//
//class Car extends Vehicle {
//    public Car() {
//        super(new NoramlDriveStrategy());
//    }
//}
//
//class SportsCar extends Vehicle {
//    public SportsCar() {
//        super(new SportDriveStrategy());
//    }
//}
//public class Strategy {
//    public static void main(String[] args) {
//        List<Vehicle> vehicles = new ArrayList<Vehicle>();
//        vehicles.add(new Car());
//        vehicles.add(new SportsCar());
//        vehicles.forEach(Vehicle::drive);
//    }
//}
