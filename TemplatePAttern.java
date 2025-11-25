//abstract class Payment {
//    public final void sendMoney() {
//        validateRequest();
//        debitAmount();
//        chargeFees();
//        creditAmount();
//    }
//    abstract  void validateRequest();
//    abstract  void debitAmount();
//    abstract  void chargeFees();
//    abstract  void creditAmount();
//}
//
//class Paytm extends Payment{
//
//    @Override
//    void validateRequest() {
//        System.out.println("validateRequest");
//    }
//
//    @Override
//    void debitAmount() {
//        System.out.println("debitAmount");
//    }
//
//    @Override
//    void chargeFees() {
//        System.out.println("chargeFees");
//    }
//
//    @Override
//    void creditAmount() {
//        System.out.println("creditAmount");
//    }
//}
//
//public class Test {
//    public static void main(String[] args) {
//        Paytm payment = new Paytm();
//        payment.sendMoney();
//    }
//}
//
//
//
