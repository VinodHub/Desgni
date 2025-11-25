//
//The Single Responsibility Principle (SRP) is one of the SOLID principles of object-oriented programming. It states that a class should have only one reason to change, meaning it should have only one responsibility.
//Here’s a simple example in Java to illustrate SRP:
//Without SRP (Violation)
//Javaclass Employee {
//public void calculateSalary() {
//    // Logic to calculate salary
//}
//
//public void saveToDatabase() {
//    // Logic to save employee details to the database
//}
//
//public void generateReport() {
//    // Logic to generate employee report
//}
//}
//
//Here, the Employee class has multiple responsibilities:
//
//Calculating salary.
//Saving data to the database.
//Generating reports.
//
//If any of these responsibilities change, the class will need to be modified, violating SRP.
//
//With SRP (Adherence)
//Javaclass Employee {
//private String name;
//private int id;
//
//// Getters and setters
//}
//
//class SalaryCalculator {
//    public void calculateSalary(Employee employee) {
//        // Logic to calculate salary
//    }
//}
//
//class EmployeeRepository {
//    public void saveToDatabase(Employee employee) {
//        // Logic to save employee details to the database
//    }
//}
//
//class ReportGenerator {
//    public void generateReport(Employee employee) {
//        // Logic to generate employee report
//    }
//}
//
//Here:
//
//Employee class handles only employee data.
//SalaryCalculator handles salary calculation.
//EmployeeRepository handles database operations.
//ReportGenerator handles report generation.
//
//Each class has a single responsibility, making the code easier to maintain and extend.


public class SingleRepoMain {
}
