//import java.util.ArrayList;
//import java.util.List;
//
//class Vehicle{
//    public int getNoOfWheels(){
//        return 2;
//    }
//}
//
//class EngineVehicle extends Vehicle{
//    public Boolean hasEngine(){
//        return true;
//    }
//}
//
//class Bicycle extends EngineVehicle{
//
//}
//
//class Cycle extends Vehicle{
//
//}
//
//class Car extends EngineVehicle{
//    @Override
//    public int getNoOfWheels(){
//        return 4;
//    }
//}
//
//
//public class Liskov {
//    public static void main(String[] args) {
//        List<EngineVehicle> vehicles = new ArrayList<EngineVehicle>();
//        vehicles.add(new Bicycle());
//        vehicles.add(new Car());
//        vehicles.forEach(v->{
//            System.out.println(v.getNoOfWheels());
//            System.out.println(v.hasEngine().toString());
//        });
//
//    }
//}