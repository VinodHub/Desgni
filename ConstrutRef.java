interface ProductInterface{
    Product getProduct(String name, int price);
}

class Product{
   String name;
   int price;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

public class ConstrutRef {
    public static void main(String[] args) {
        ProductInterface productInterface = Product::new;
        Product product= productInterface.getProduct("vinod",10);

    }
}
