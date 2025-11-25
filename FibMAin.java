import java.util.*;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.counting;

class Fib extends RecursiveTask<Integer> {
    int n;
    Fib(int n) {
        this.n = n;
    }
    @Override
    protected Integer compute() {
        if(n<=1){
            return n;
        }
        Fib f1 = new Fib(n-1);
        f1.fork();
        Fib f2 = new Fib(n-2);
        return f2.compute() + f1.join();
    }
}


public class FibMAin {

    public static void main(String[] args) {

//        Fib fib = new Fib(5);
//        int result=ForkJoinPool.commonPool().invoke(fib);
//        System.out.println(result);
//        Stream.iterate(new int[]{0,1}, f->new int[]{f[1],f[0]+f[1]}).limit(10)
//                .map(f->f[0]).forEach(System.out::println);
//        List<Integer> input = new ArrayList<>();
//        IntStream.range(1,10).forEach(k->{
//            input.add(k);
//        });
//        ReverseList reverseList =new ReverseList(input);
//        reverseList.reverse();
//         int[] array = {1,1,2,3,4,5,2,3,4};
//         IntStream inputs = Arrays.stream(array);
//         inputs.collect(Collectors.groupingBy(identity())





                  //.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.naturalOrder())).findFirst().ifPresent(System.out::println);


    }
}
