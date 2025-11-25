import java.util.concurrent.Semaphore;

class Foo{
    Semaphore lock1;
    Semaphore lock2;
    public Foo() throws InterruptedException {
        lock1 = new Semaphore(1);
        lock2 = new Semaphore(1);
        lock1.acquire();
        lock2.acquire();
    }

    void first() throws InterruptedException {
        System.out.println("first");
        lock1.release();
    }
    void second() throws InterruptedException {
        lock1.acquire();
        lock1.release();
        System.out.println("second");
        lock2.release();
    }
    void third() throws InterruptedException {
        lock2.acquire();
        lock2.release();
        System.out.println("third");

    }
}
public class ThreadCallOrder {
    public static void main(String[] args) throws InterruptedException {
        Foo foo = new Foo();
        Thread thread1 = new Thread(()->{
            try {
                foo.first();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread thread2 = new Thread(()->{
            try {
                foo.second();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread thread3 = new Thread(()->{
            try {
                foo.third();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        thread3.start();
        thread1.start();
        thread2.start();
    }
}
