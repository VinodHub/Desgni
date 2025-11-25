import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

class Exam implements Runnable{
    @Override
    public void run() {
        IntStream.range(0, 10).forEach(System.out::println);
    }
}

public class ThreadPoolExample
{
    public static void main(String[] args) {
      ExecutorService threadPoolExecutor = Executors.newVirtualThreadPerTaskExecutor();
      threadPoolExecutor.submit(new Exam());


    }
}
