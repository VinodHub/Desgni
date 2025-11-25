import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;


class Employee {

    private String name;

    private int age;

    private String id;

    public Employee(String name, int age, String id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return age == employee.age && Objects.equals(name, employee.name) && Objects.equals(id, employee.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, id);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", id='" + id + '\'' +
                '}';
    }
}

public class TestCode {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        List<Employee> employees = createEmpList();


        String result= employees.stream().
                collect(Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getAge)),
                        (Optional<Employee> employee)-> employee.map(Employee::getName).orElse(null)
                        ));
        System.out.println(result);



 //       employees.removeIf(e->e.getName().equalsIgnoreCase("vijay"));

//        Spliterator<Employee> iterator = employees.spliterator();
//        iterator.forEachRemaining(c->{
//            System.out.println(c.getName());
//        });




        //int age = employees.stream().collect(Collectors.maxBy(Comparator.comparing(Employee::getAge))).get().getAge();

//        int age = employees.stream().collect(collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getAge)),
//                (Optional<Employee> employee) ->employee.isPresent()?employee.get().getAge():null));
//                System.out.println("age is : "+age);

//        employees.stream().collect(Collectors.groupingBy(Employee::getAge)).forEach((key,value)->{
//            System.out.println("key is : ");
//        });

        Stream<Stream<String>> input = Stream.of(Stream.of("vinod"),Stream.of("kumar"));
        //input.map(Function.identity()).forEach(System.out::println);
        //input.flatMap(Function.identity()).forEach(System.out::println);


        List<String> departmentList = new ArrayList<>();
        departmentList.add("Supply");
        departmentList.add("HR");
        departmentList.add("Sales");
        departmentList.add("Marketing");
        departmentList.add("Insurance");
        departmentList.add("Security");
        departmentList.add("Finance");


        // departmentList.parallelStream().sorted(Comparator.naturalOrder()).forEachOrdered(System.out::println);


        Map<String, String> map = new HashMap<>();
        map.put("India", "Delhi");
        map.put("USA", "Washington DC");
        map.put("Japan", "Tokyo");
        map.put("China", "Beijing");
        map.put("Germany", "Berlin");
        map.put("England", "London");

        //map.replace("England","London1");
        //map.computeIfAbsent("test", s -> "tttttttttttttttt");

        //map.entrySet().parallelStream().sorted(Map.Entry.comparingByValue()).forEachOrdered(System.out::println);


//        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() -> {
//            try {
//                TimeUnit.SECONDS.sleep(1);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            return "test";
//        });
//        CompletableFuture<String> completableFuture1 = CompletableFuture.supplyAsync(()->{
//            try {
//                TimeUnit.SECONDS.sleep(1);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            return "completed";
//        });
//        CompletableFuture<String> completableFuture1 = completableFuture.thenApply(name -> {
//            try {
//                TimeUnit.SECONDS.sleep(1);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            return name + "completed";
//        });

//        System.out.println("In main thread");
//        String result = completableFuture1.get();
//        System.out.println(result);
//        System.out.println("after call invoking");



        // employees.stream().map(Employee::getId).forEach(System.out::println);

//        int result= employees.stream().map(Employee::getAge).reduce(0, Integer::sum);
//        System.out.println(result);

//        Stream<Stream> inputs = Stream.of(Stream.of("vinod"), Stream.of("kumar"));
//        inputs.flatMap(Stream::distinct).forEachOrdered(System.out::println);

//        List<List<String>> list = Arrays.asList( Arrays.asList("Eazy"),
//                Arrays.asList("Bytes"));
//        System.out.println(list);
//        list.stream().map(Collection::stream).forEach(System.out::println);
//        list.stream().flatMap(Collection::stream).forEach(System.out::println);

//        List<? extends Number> list = new ArrayList<>();
//        List<? super Number> list1 = new ArrayList<>();


//        Stream<Stream<String>> input = Stream.of(Stream.of("vinod"),Stream.of("kumar"));
//        input.flatMap(s->{
//            System.out.println(s);
//            return Stream.empty();
//        });


//        List<String> keywords = Arrays.asList("Apple", "Ananas", "Mango", "Banana", "Beer", "Apple", "Mango",
//                "Mango");
//        String result ="vinodv";
//
//        keywords.stream().collect(Collectors.groupingBy(Function.identity(),counting())).forEach((k, v) -> {
//            System.out.println(k+ " : "+v);
//        });


//        result.chars()
//                .mapToObj(i -> Character.valueOf((char) i))
//                .collect(Collectors.groupingBy(Function.identity(),counting()))
//                .forEach((k,v)->{
//                    System.out.println(k+ " : "+v);
//                });


//        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]})
//                .limit(limit)
//                .map(f -> f[0])
//                .forEach(System.out::println);
//       Stream.iterate(new int[]{0,1},f->new int[]{f[1],f[0]+f[1]}).limit(10)
//               .map(f->f[0]).forEach(System.out::println);
    }


    private static List<Employee> createEmpList() {

        List<Employee> lst = new ArrayList<>();

        lst.add(new Employee("saravana", 30, "LTI01"));

        lst.add(new Employee("mano", 28, "LTI02"));

        lst.add(new Employee("vijay", 35, "LTI05"));

        lst.add(new Employee("madhan", 30, "LTI03"));

        lst.add(new Employee("saravana", 30, "LTI01"));

        lst.add(new Employee("deepak", 28, "LTI09"));

        return lst;

    }

}







