import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

class Prod implements  Runnable{
    Queue<Integer> queues;
    int MAX_SIZE;
    Prod(Queue<Integer> queues, int size){
        this.queues = queues;
        this.MAX_SIZE = size;
    }
    public void run() {
        while(true){
            synchronized (queues){
                while(queues.size()==MAX_SIZE){
                    try {
                        queues.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                Random random = new Random();
                int randomNum =(int) random.nextInt(MAX_SIZE);
                System.out.println("producer : " + randomNum);
                queues.add(randomNum);
                queues.notifyAll();
            }
        }
    }
}

class Cons implements  Runnable{
    Queue<Integer> queues;
    int MAX_SIZE;
    Cons(Queue<Integer> queues,int size){
        this.queues = queues;
        this.MAX_SIZE = size;
    }
    public void run() {
        while(true){
            synchronized (queues){
                while(queues.isEmpty()){
                    try {
                        queues.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
               int result = queues.remove();
                System.out.println("consumer : " + result);
                queues.notifyAll();
            }
        }
    }
}

public class ProdConsMain {
    public static void main(String[] args) {
        Queue<Integer> queues = new LinkedList<>();
        int maxSize = 10;
        Thread prodTh = new Thread(new Prod(queues,10));
        Thread consTh = new Thread(new Cons(queues,10));
        prodTh.start();
        consTh.start();
    }
}
