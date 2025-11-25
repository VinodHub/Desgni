import java.util.concurrent.RecursiveTask;
import java.util.stream.Stream;

class Fibo{

    public  int fibRecursion(int count) {
        if (count == 0) {
            return 0;
        }

        if (count == 1 || count == 2) {
            return 1;
        }

        // calling function recursively for nth Fibonacci
        return fibRecursion(count - 1) + fibRecursion(count - 2);
    }
}
public class Test {
    public static void main(String[] args) {
          Fibo fibo = new Fibo();
          int result  = fibo.fibRecursion(5);
        System.out.println(result);
    }
}



