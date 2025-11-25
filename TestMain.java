class ConsProd{
    int number;
    boolean isEmpty = true;

    synchronized void produce(int data) throws InterruptedException {
        while (!isEmpty){
            wait();
        }
        number = data;
        System.out.println("Producer Number is : "+number);
        isEmpty = false;
        notify();
    }
    synchronized void consume() throws InterruptedException {
        while (isEmpty){
            wait();
        }
        System.out.println("Consumer Number is : "+number);
        isEmpty = true;
        notify();
    }
}
public class TestMain {
    public static void main(String[] args) {
        ConsProd consProd = new ConsProd();
        Thread producerThread =  new Thread(()->{
            for (int i= 0;i<100;i++){
                try {
                    consProd.produce(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consThread =  new Thread(()->{
            while (true){
                try {
                    consProd.consume();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        producerThread.start();
        consThread.start();

    }
}
