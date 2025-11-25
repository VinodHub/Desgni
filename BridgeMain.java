//interface BreatheImplementor{
//    void breathe();
//}
//class WaterBreatheImplementor implements BreatheImplementor{
//
//    @Override
//    public void breathe() {
//        System.out.println("Water");
//    }
//}
//class AirBreatheImplementor implements BreatheImplementor{
//
//    @Override
//    public void breathe() {
//        System.out.println("air");
//    }
//}
//
//
//abstract class LivingAbstractor {
//    BreatheImplementor breatheImplementor;
//
//    public LivingAbstractor(BreatheImplementor breatheImplementor) {
//        this.breatheImplementor = breatheImplementor;
//    }
//
//    abstract public void breathe();
//}
//
//class Dog extends LivingAbstractor{
//    BreatheImplementor breatheImplementor;
//    public  Dog(BreatheImplementor breatheImplementor){
//        super(breatheImplementor);
//    }
//
//    @Override
//    public void breathe() {
//        breatheImplementor.breathe();
//    }
//}
//
//class Fish extends LivingAbstractor{
//    private BreatheImplementor breatheImplementor;
//    public  Fish(BreatheImplementor breatheImplementor){
//        super(breatheImplementor);
//    }
//
//    @Override
//    public void breathe() {
//        breatheImplementor.breathe();
//    }
//}
//
//
//public class BridgeMain {
//    public static void main(String[] args) {
//        Dog dog = new Dog(new AirBreatheImplementor());
//        dog.breathe();
//    }
//}
