import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum VehicleType {
    TWO_WHEELER,
    FOUR_WHEELER;
}

class Vehicle {
    int id;
    VehicleType type;
    String name;

    public Vehicle(int id, VehicleType type, String name) {
        this.id = id;
        this.type = type;
        this.name = name;
    }
}

class Ticket {
    long entryTime;
    Vehicle vehicle;
    ParkingSpot parkingSpot;

    public Ticket(long entryTime, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.entryTime = entryTime;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
    }
}

class ParkingManagerFactory {
    ParkingSportManger get(VehicleType vehicleType) {
        return switch (vehicleType) {
            case VehicleType.TWO_WHEELER -> new TwoWheelerParkingSportManger(null, null);
            case VehicleType.FOUR_WHEELER -> new FourWheelerParkingSportManger(null, null);
        };
    }
}


class EntranceGate {
    Vehicle vehicle;
    ParkingSportManger parkingSportManger;
    ParkingManagerFactory parkingManagerFactory;
    Ticket ticket;

    ParkingSpot findSpot(VehicleType vehicleType) {
        parkingSportManger = parkingManagerFactory.get(vehicleType);
        return parkingSportManger.findSpot(vehicle);
    }

    void bookSpot() {
        parkingSportManger.parkVehicle(vehicle);
    }

    void generateTicket(Vehicle vehicle, ParkingSpot parkingSpot) {
        System.out.println(STR."Ticket generated for vehicle : \{vehicle.id} with parkingSpot : \{parkingSpot.name}");

    }
}

class PriceStrategy {
    int price() {
        return 5;
    }
}

class TwoWheelerPriceStrategy extends PriceStrategy {
    int price() {
        return 10;
    }
}

class FourWheelerPriceStrategy extends PriceStrategy {
    int price() {
        return 20;
    }
}

abstract class CostComputation {
    PriceStrategy priceStrategy;

    CostComputation(PriceStrategy priceStrategy) {
        this.priceStrategy = priceStrategy;
    }

    abstract void compute();
}

class TwoWheelerCostComputation extends CostComputation {

    TwoWheelerCostComputation() {
        super(new TwoWheelerPriceStrategy());
    }

    @Override
    void compute() {
        this.priceStrategy.price();
    }
}

class FourWheelercostComputation extends CostComputation {
    FourWheelercostComputation() {
        super(new FourWheelerPriceStrategy());
    }

    @Override
    void compute() {
        this.priceStrategy.price();
    }
}

class CostComputationFactory {

    CostComputation get(VehicleType vehicleType) {
        if (vehicleType.equals(VehicleType.TWO_WHEELER)) {
            return new TwoWheelerCostComputation();
        } else {
            return new FourWheelercostComputation();
        }
    }
}


class ExitGate {
    Vehicle vehicle;
    Ticket ticket;
    CostComputation costComputation;
    CostComputationFactory costComputationFactory;
    ParkingSportManger parkingSportManger;
    ParkingManagerFactory parkingManagerFactory;

    void cost() {
        costComputation.compute();
    }

    void payment() {
        System.out.println("payment completed");
    }

    void removeVehicle() {
        parkingSportManger.removeVehicle(vehicle);
    }
}

class ParkingSpot {
    int id;
    boolean isEmpty;
    Vehicle vehicle;
    int price;
    String name;

    public ParkingSpot(String name) {
        this.name = name;
    }

    void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        isEmpty = false;
        System.out.println(STR."Vehicle parked : \{vehicle.id}");
    }

    void removeVehicle() {
        System.out.println(STR."Vehicle removed from parking : \{vehicle.id}");
        this.vehicle = null;
        isEmpty = true;
    }

    int price() {
        return 5; //Default Price
    }
}

class TwoWheelerParkingSpot extends ParkingSpot {

    public TwoWheelerParkingSpot(String name) {
        super(name);
    }

    int price() {
        return this.price * 10;
    }
}

class FourWheelerParkingSpot extends ParkingSpot {
    public FourWheelerParkingSpot(String name) {
        super(name);
    }

    int price() {
        return this.price * 20;
    }
}

class ParkingSportManger {
    List<ParkingSpot> parkingSpotList;
    ParkingStrategy parkingStrategy;
    Map<Vehicle, ParkingSpot> parkingSpotMap = new HashMap<>();


    public ParkingSportManger(List<ParkingSpot> parkingSpotList,
                              ParkingStrategy parkingStrategy) {
        this.parkingSpotList = parkingSpotList;
        this.parkingStrategy = parkingStrategy;
    }

    ParkingSpot findSpot(Vehicle vehicle) {
        ParkingSpot parkingSpot = this.parkingStrategy.findSpot();
        System.out.println(STR."Parking strategy :\{parkingSpot.name}");
        parkingSpotMap.put(vehicle, parkingSpot);
        return parkingSpot;
    }

    void addParkingSpot(ParkingSpot parkingSpot) {
        parkingSpotList.add(parkingSpot);
    }

    void removeParkingSport(ParkingSpot parkingSpot) {
        parkingSpotList.remove(parkingSpot);
    }

    void parkVehicle(Vehicle vehicle) {
        ParkingSpot parkingSpot = findSpot(vehicle);
        parkingSpot.parkVehicle(vehicle);
    }

    void removeVehicle(Vehicle vehicle) {
        ParkingSpot parkingSpot = parkingSpotMap.get(vehicle);
        parkingSpot.removeVehicle();
        parkingSpotMap.remove(vehicle);
    }
}

class TwoWheelerParkingSportManger extends ParkingSportManger {
    public TwoWheelerParkingSportManger(List<ParkingSpot> parkingSpotList, ParkingStrategy parkingStrategy) {
        super(parkingSpotList, parkingStrategy);
    }
}

class FourWheelerParkingSportManger extends ParkingSportManger {
    public FourWheelerParkingSportManger(List<ParkingSpot> parkingSpotList, ParkingStrategy parkingStrategy) {
        super(parkingSpotList, parkingStrategy);
    }
}

interface ParkingStrategy {
    ParkingSpot findSpot();
}

class NearToEntranceParkingStrategy implements ParkingStrategy {
    @Override
    public ParkingSpot findSpot() {
        return new ParkingSpot("NearToEntranceParkingStrategy:ParkingSpot");
    }
}

class NearToElevatorParkingStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findSpot() {
        return new ParkingSpot("NearToElevatorParkingStrategy:ParkingSpot");
    }
}

class DefaultParkingStrategy implements ParkingStrategy {
    @Override
    public ParkingSpot findSpot() {
        return new ParkingSpot("DefaultParkingStrategy:ParkingSpot");
    }
}

public class ParkingLotMain {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle(1, VehicleType.TWO_WHEELER, "vinod");
        ParkingSpot parkingSpot = new TwoWheelerParkingSpot("TwoWheelerParkingSpot");
        List<ParkingSpot> parkingSpots = new ArrayList<>();
        parkingSpots.add(parkingSpot);
        ParkingStrategy parkingStrategy = new NearToElevatorParkingStrategy();
        ParkingSportManger parkingSportManger = new TwoWheelerParkingSportManger(parkingSpots, parkingStrategy);
        parkingSportManger.parkVehicle(vehicle);
        parkingSportManger.removeVehicle(vehicle);
    }
}
