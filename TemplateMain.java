abstract class Order {
    final void createOrder() {
        selectProduct();
        packProduct();
        makePayment();
        deliverProduct();
    }
    abstract void selectProduct();
    abstract void makePayment();
    void packProduct() {
        System.out.println("paking the product");
    }
    abstract void deliverProduct();
}

class OnlineOrder extends Order {
    @Override
    void selectProduct() {
        System.out.println("select online product");
    }

    @Override
    void makePayment() {
        System.out.println("Make online payment");
    }

    @Override
    void deliverProduct() {
        System.out.println("Deliver online product");
    }
}

class OfflineOrder extends Order {
    @Override
    void selectProduct() {
        System.out.println("select offline product");
    }

    @Override
    void makePayment() {
        System.out.println("select offline payment");
    }

    @Override
    void deliverProduct() {
        System.out.println("Deliver offline product");
    }
}


public class TemplateMain {
    public static void main(String[] args) {
//        Order order = new OnlineOrder();
//        order.createOrder();
        String str1 = "hello";
        String str2 = "hello";
        String str3 = new String("hello");
        String str4 = new String(str1);

        System.out.println(str1 == str2); // true (both refer to the same object in the string pool)
        System.out.println(str1 == str3); // false (str3 is a new object in the heap)
        System.out.println(str4 == str3); // false (str3 is a new object in the heap)
        System.out.println(str1.equals(str3)); // true (content is the same)

    }
}
