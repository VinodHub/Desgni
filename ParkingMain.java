//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//enum CarType {
//    EV,
//    SUV,
//    SEDAN
//}
//
//class ParkingUtils {
//      ParkingSpot findRegularParkingSpot(List<ParkingSpot> parkingSpots) {
//        for (ParkingSpot parkingSpot : parkingSpots) {
//            if (parkingSpot.getType() == ParkingSpotType.REGULAR && parkingSpot.getParkedCar() == null) {
//                return parkingSpot;
//            }
//        }
//        return null;
//    }
//
//    public  ParkingSpot findSUVParkingSpot(List<ParkingSpot> parkingSpots) {
//        for (ParkingSpot parkingSpot : parkingSpots) {
//            if (parkingSpot.getType() == ParkingSpotType.SUV && parkingSpot.getParkedCar() == null) {
//                return parkingSpot;
//            }
//        }
//        return null;
//    }
//
//    public  ParkingSpot findEVParkingSpot(List<ParkingSpot> parkingSpots) {
//        for (ParkingSpot parkingSpot : parkingSpots) {
//            if (parkingSpot.getType() == ParkingSpotType.EV && parkingSpot.getParkedCar() == null) {
//                return parkingSpot;
//            }
//        }
//        return null;
//    }
//}
//
//abstract class ParkingStrategy {
//    public abstract ParkingSpot park(ParkingLot parkingLot, Car car) throws ParkingLotException;
//}
//
//class EVParkingStrategy extends ParkingStrategy {
//    @Override
//    public ParkingSpot park(ParkingLot parkingLot, Car car) throws ParkingLotException {
//        List<ParkingSpot> parkingSpots = parkingLot.parkingSpots;
//        ParkingUtils parkingUtils = new ParkingUtils();
//        ParkingSpot parkingSpotAvailable = parkingUtils.findEVParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) parkingSpotAvailable = parkingUtils.findSUVParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) parkingSpotAvailable = parkingUtils.findRegularParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) throw new ParkingSpotNotAvailableException();
//        parkingSpotAvailable.setParkedCar(car);
//        return parkingSpotAvailable;
//    }
//}
//
//class SUVParkingStrategy extends ParkingStrategy {
//    @Override
//    public ParkingSpot park(ParkingLot parkingLot, Car car) throws ParkingLotException {
//        List<ParkingSpot> parkingSpots = parkingLot.parkingSpots;
//        ParkingUtils parkingUtils = new ParkingUtils();
//        ParkingSpot parkingSpotAvailable = parkingUtils.findSUVParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) parkingSpotAvailable = parkingUtils.findEVParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) throw new ParkingSpotNotAvailableException();
//        parkingSpotAvailable.setParkedCar(car);
//        return parkingSpotAvailable;
//    }
//}
//
//class SedanParkingStrategy extends ParkingStrategy {
//    @Override
//    public ParkingSpot park(ParkingLot parkingLot, Car car) throws ParkingLotException {
//        List<ParkingSpot> parkingSpots = parkingLot.parkingSpots;
//        ParkingUtils parkingUtils = new ParkingUtils();
//        ParkingSpot parkingSpotAvailable = parkingUtils.findRegularParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) parkingSpotAvailable = parkingUtils.findSUVParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) parkingSpotAvailable = parkingUtils.findEVParkingSpot(parkingSpots);
//        if (parkingSpotAvailable == null) throw new ParkingSpotNotAvailableException();
//        parkingSpotAvailable.setParkedCar(car);
//        return parkingSpotAvailable;
//    }
//}
//
//
//static class Valet {
//
//    private Integer ticketNumber = 1;
//    private final ParkingStrategy evParkingStrategy = new EVParkingStrategy();
//    private final ParkingStrategy suvParkingStrategy = new SUVParkingStrategy();
//    private final ParkingStrategy sedanParkingStrategy = new SedanParkingStrategy();
//
//    private final Map<Ticket, ParkingSpot> ticketToParkingSpotMap = new HashMap<>();
//
//    public Valet() {
//
//    }
//
//    public Ticket parkCar(ParkingLot parkingLot, Customer customer) {
//        try {
//            Car car = customer.getCar();
//            ParkingStrategy parkingStrategy = findStrategyToPark(car);
//            ParkingSpot parkingSpot = parkingStrategy.park(parkingLot, car);
//            Ticket ticket = assignTicket(parkingSpot);
//            return ticket;
//        } catch (ParkingLotException ex) {
//            System.out.println("Failed to secure parking spot.");
//        }
//        return null;
//    }
//
//    public void unparkCar(Ticket ticket) throws TicketNotFoundException {
//        ParkingSpot parkingSpot = ticketToParkingSpotMap.get(ticket);
//        if (parkingSpot == null) throw new TicketNotFoundException();
//        parkingSpot.setParkedCar(null);
//        ticketToParkingSpotMap.remove(ticket);
//    }
//
//    private ParkingStrategy findStrategyToPark(Car car) {
//        switch (car.getType()) {
//            case EV:
//                return evParkingStrategy;
//            case SUV:
//                return suvParkingStrategy;
//            case SEDAN:
//                return sedanParkingStrategy;
//            default:
//                return null;
//        }
//    }
//}
//
//private Ticket assignTicket(ParkingSpot parkingSpot) throws TicketGenerationFailedException {
//    try {
//        Ticket ticket = new Ticket(ticketNumber++);
//        ticketToParkingSpotMap.put(ticket, parkingSpot);
//        return ticket;
//    } catch (Exception ex) {
//        throw new TicketGenerationFailedException();
//    }
//}
//
//
//class ParkingLotException extends Exception {
//    public ParkingLotException(String message) {
//        super("Please try after sometime. " + message);
//    }
//}
//
//class ParkingSpotNotAvailableException extends ParkingLotException {
//
//    public ParkingSpotNotAvailableException() {
//        super("Parking Spot Not Available");
//    }
//}
//
//class TicketGenerationFailedException extends ParkingLotException {
//    public TicketGenerationFailedException() {
//        super("Could Not Generate Ticket.");
//    }
//}
//
//class TicketNotFoundException extends ParkingLotException {
//    public TicketNotFoundException() {
//        super("Invalid Ticket. Please give valid ticket.");
//    }
//}
//
//class Ticket {
//    private final Integer id;
//
//    public Ticket(Integer id) {
//        this.id = id;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//
//        Ticket ticket = (Ticket) o;
//
//        return id.equals(ticket.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return id.hashCode();
//    }
//
//    public Integer getId() {
//        return id;
//    }
//}
//
//static class Customer {
//    private Integer id;
//    private Car car;
//    private Ticket ticket;
//
//    public Customer(Integer id, Car car) {
//        this.id = id;
//        this.car = car;
//    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public Car getCar() {
//        return car;
//    }
//
//    public void setCar(Car car) {
//        this.car = car;
//    }
//
//    public Ticket getTicket() {
//        return ticket;
//    }
//
//    public void setTicket(Ticket ticket) {
//        this.ticket = ticket;
//    }
//}
//
//enum ParkingSpotType {
//    EV,
//    SUV,
//    REGULAR
//}
//
//static class ParkingSpot {
//    private Integer id;
//    private ParkingSpotType type;
//    private Car parkedCar;
//
//    public ParkingSpot(Integer id, ParkingSpotType type) {
//        this.id = id;
//        this.type = type;
//    }
//
//    @Override
//    public String toString() {
//        return "ParkingSpot{" +
//                "id=" + id +
//                ", type=" + type +
//                ", parkedCar=" + parkedCar +
//                '}';
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//
//        ParkingSpot that = (ParkingSpot) o;
//
//        if (!id.equals(that.id)) return false;
//        return type == that.type;
//    }
//
//    @Override
//    public int hashCode() {
//        int result = id.hashCode();
//        result = 31 * result + type.hashCode();
//        return result;
//    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public ParkingSpotType getType() {
//        return type;
//    }
//
//    public void setType(ParkingSpotType type) {
//        this.type = type;
//    }
//
//    public Car getParkedCar() {
//        return parkedCar;
//    }
//
//    public void setParkedCar(Car parkedCar) {
//        this.parkedCar = parkedCar;
//    }
//}
//
//static class ParkingLot {
//    public List<ParkingSpot> parkingSpots;
//
//    public ParkingLot() {
//        parkingSpots = new ArrayList<>();
//    }
//
//    void addParkingSpot(ParkingSpot parkingSpot) {
//        parkingSpots.add(parkingSpot);
//    }
//
//    void removeParkingSpot(ParkingSpot parkingSpot) {
//        parkingSpots.remove(parkingSpot);
//    }
//
//    @Override
//    public String toString() {
//        String res = "";
//        for (ParkingSpot parkingSpot : parkingSpots) {
//            res += parkingSpot.toString() + " , ";
//        }
//        return res;
//    }
//}
//
//static class Car {
//     String licensePlate;
//      CarType type;
//
//
//    public Car(String licensePlate, CarType type) {
//        this.licensePlate = licensePlate;
//        this.type = type;
//    }
//
//    public String getLicensePlate() {
//        return licensePlate;
//    }
//
//    public CarType getType() {
//        return type;
//    }
//}
//
// class ParkingMainTest {
//    public void main(String[] args) {
//        ParkingLot parkingLot = new ParkingLot();
//        ParkingSpot evSpot1 = new ParkingSpot(1, ParkingSpotType.EV);
//        ParkingSpot evSpot2 = new ParkingSpot(2, ParkingSpotType.EV);
//        ParkingSpot evSpot3 = new ParkingSpot(3, ParkingSpotType.EV);
//        ParkingSpot suvSpot1 = new ParkingSpot(1, ParkingSpotType.SUV);
//        ParkingSpot suvSpot2 = new ParkingSpot(2, ParkingSpotType.SUV);
//        ParkingSpot suvSpot3 = new ParkingSpot(3, ParkingSpotType.SUV);
//        ParkingSpot regularSpot1 = new ParkingSpot(1, ParkingSpotType.REGULAR);
//        ParkingSpot regularSpot2 = new ParkingSpot(2, ParkingSpotType.REGULAR);
//        ParkingSpot regularSpot3 = new ParkingSpot(3, ParkingSpotType.REGULAR);
//
//        parkingLot.parkingSpots.add(evSpot1);
//        parkingLot.parkingSpots.add(regularSpot1);
////        parkingLot.parkingSpots.add(suvSpot1);
//
//        parkingLot.parkingSpots.add(evSpot2);
//        parkingLot.parkingSpots.add(regularSpot2);
////        parkingLot.parkingSpots.add(suvSpot2);
//
//        parkingLot.parkingSpots.add(evSpot3);
//        parkingLot.parkingSpots.add(regularSpot3);
////        parkingLot.parkingSpots.add(suvSpot3);
//
//
//        // creating cars
//        Car ev1 = new Car("EV1", CarType.EV);
//        Car ev2 = new Car("EV2", CarType.EV);
//        Car ev3 = new Car("EV3", CarType.EV);
//
//        Car suv1 = new Car("SUV1", CarType.SUV);
//        Car suv2 = new Car("SUV2", CarType.SUV);
//        Car suv3 = new Car("SUV3", CarType.SUV);
//
//        Car sedan1 = new Car("SEDAN1", CarType.SEDAN);
//        Car sedan2 = new Car("SEDAN2", CarType.SEDAN);
//        Car sedan3 = new Car("SEDAN3", CarType.SEDAN);
//
//        // creating customers
//        Customer customerWithEV1 = new Customer(1, ev1);
//        Customer customerWithSUV1 = new Customer(2, suv1);
//        Customer customerWithSedan1 = new Customer(3, sedan1);
//
//        // creating valet
//        System.out.println(parkingLot);
//
//        Valet valet = new Valet();
//
//        Ticket ticketSedan1 = valet.parkCar(parkingLot, customerWithSedan1);
//        Ticket ticketSUV1 = valet.parkCar(parkingLot, customerWithSUV1);
//        Ticket ticketEV1 = valet.parkCar(parkingLot, customerWithEV1);
//
//        System.out.println(parkingLot);
//
//        try {
//            valet.unparkCar(ticketSUV1);
//        } catch (Exception ex) {
//            System.out.println(ex.getMessage());
//        }
//
//        System.out.println(parkingLot);
//    }
//}
