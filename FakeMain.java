import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

interface ArthmeticOperation{
    int performOperation(int a, int b);
}

public class FakeMain {
    public static void main(String[] args) {
        UnaryOperator <String> unaryOperator = s -> s.toUpperCase();
        System.out.println(unaryOperator.apply("vinod"));
    }



}
