//import java.util.concurrent.Semaphore;
//import java.util.function.IntConsumer;
//
//class TestFizzBuzz {
//    private int n;
//    private Semaphore fizzSemaphore = new Semaphore(1);
//    private Semaphore buzzSemaphore = new Semaphore(1);
//    private Semaphore fizzbuzzSemaphore = new Semaphore(1);
//    private Semaphore numberSemaphore = new Semaphore(1);
//
//    public TestFizzBuzz(int n) {
//        this.n = n;
//    }
//
//    public void fizz(int number) throws InterruptedException {
//        fizzSemaphore.acquire();
//        System.out.println("Number with fizz is : "+number);
//        fizzSemaphore.release();
//        numberSemaphore.release();
//    }
//
//    public void buzz(int number) throws InterruptedException {
//        buzzSemaphore.acquire();
//        System.out.println("Number with buzz is : "+number);
//        buzzSemaphore.release();
//        numberSemaphore.release();
//    }
//
//    public void fizzbuzz(int number) throws InterruptedException {
//        fizzbuzzSemaphore.acquire();
//        System.out.println("Number with fizzBuzz is : "+number);
//        fizzbuzzSemaphore.release();
//        numberSemaphore.release();
//    }
//
//    public void number() throws InterruptedException {
//        for (int i = 1; i <= n; ++i) {
//            numberSemaphore.acquire();
//            if (i % 15 == 0) {
//                fizzbuzz(i);
//            }else if (i % 3 == 0) {
//                fizz(i);
//            }else if (i % 5 == 0) {
//                buzz(i);
//            } else {
//                numberSemaphore.release();
//            }
//        }
//    }
//}
//
//
//public class FizzBuzz {
//    public static void main(String[] args) throws InterruptedException {
//     TestFizzBuzz testFizzBuzz = new TestFizzBuzz(100);
//     testFizzBuzz.number();
//    }
//}
