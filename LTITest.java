//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Collectors;
//
//class Student {
// public String name;
// public String extra_class;
//
// public  Student(String name, String extra_class){
//     this.name = name;
//     this.extra_class =extra_class;
// }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getExtra_class() {
//        return extra_class;
//    }
//}
//
//public class LTITest {
//    public static void main(String[] args) {
//
//        // we have the list. We don’t care from where/how we get the list
//        List<Student> students = new ArrayList<>();
//        //get the list of students for each extra class
//        //dance
//        students.add(new Student("vinod","dance"));
//        students.add(new Student("vinod1","music"));
//        students.add(new Student("vinod2","music"));
//        students.add(new Student("vinod3","yoga"));
//        students.add(new Student("vinod4","dance"));
//
//      //  students.stream().filter(student -> student.extra_class.equalsIgnoreCase("dance")).collect(Collectors.toList());
//
//        students.stream().collect(Collectors.groupingBy(Student::getExtra_class)).forEach((key,value)->{
//            System.out.println(key);
//            value.stream().forEach(va->System.out.println(va.name));
//            System.out.println();
//        });
//
//
//    }
//}
//
//
