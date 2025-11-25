//import java.util.LinkedList;
//import java.util.Queue;
//import java.util.stream.Stream;
//
//class Connection {
//    String name;
//
//    public Connection(String name) {
//        this.name = name;
//    }
//
//    @Override
//    public String toString() {
//        return "Connection name is : " + name;
//    }
//}
//
//class ConnectionPool {
//    int limit;
//    Queue<Connection> pool;
//
//    public ConnectionPool(int limit, Queue<Connection> pool) {
//        this.limit = limit;
//        this.pool = pool;
//    }
//
//    void init() {
//        Stream.iterate(1, n -> n + 1)
//                .limit(limit)
//                .forEach(x -> {
//                            pool.add(new Connection("Vinod : " + x));
//                        }
//                );
//    }
//
//    Connection get(){
//        return this.pool.poll();
//    }
//
//    void put(Connection connection){
//        this.pool.offer(connection);
//    }
//
//    void remove(Connection connection){
//        this.pool.remove(connection);
//    }
//
//    void print(){
//        System.out.println("============");
//        pool.forEach(System.out::println);
//        System.out.println("============");
//    }
//}
//
//public class ObjectPool {
//    public static void main(String[] args) {
//        Queue<Connection>  queue = new LinkedList<>();
//        ConnectionPool connectionPool =  new ConnectionPool(10,queue);
//        connectionPool.init();
//        connectionPool.print();
//        Connection connection = connectionPool.get();
//        System.out.println(connection.toString());
//        connectionPool.print();
//
//
//    }
//}
//
//
//
