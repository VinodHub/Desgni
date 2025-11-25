import java.util.Random;

class ProdCons {
    int value;
    boolean isEmpty = Boolean.TRUE;

    synchronized void produce(int data) throws InterruptedException {
        while (!isEmpty) {
            wait();
        }
        value = data;
        isEmpty = Boolean.FALSE;
        System.out.println("Data inside producer : " + value);
        notify();
    }

    synchronized void Consume() throws InterruptedException {
        while (isEmpty) {
            wait();
        }
        isEmpty = Boolean.TRUE;
        System.out.println("Data inside consumer : " +(++value));
        notify();
    }
}

public class ThreadMain {
    public static void main(String[] args) throws InterruptedException {
      ProdCons prodCons = new ProdCons();
      Thread producerThread = new Thread(()->{
          for (int i = 0;i<100;i=i+2){
              try {
                  prodCons.produce(i);
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }
          }
      });

        Thread consThread = new Thread(()->{
            for (int i = 0;i<100;i++){
                try {
                    prodCons.Consume();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        producerThread.start();
        consThread.start();
    }
}
