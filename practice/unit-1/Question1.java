import java.util.*;
import java.util.stream.*;
class Employee{
  int empId;
  String name;
  String department;
  double salary;
  double performanceRating;

  Employee(int empId,String name, String department, double salary, double performanceRating ){
    this.empId = empId;
    this.name = name;
    this.department = department;
    this.salary = salary;
    this.performanceRating = performanceRating;
  }

  public String toString(){
    return empId+" "+name+" "+department+" "+salary+" "+performanceRating;
  }
}
public class Question1 {
  public static void main(String[] args) {
    ArrayList<Employee> li = new ArrayList<>();
    li.add(new Employee(1, "Sudhanshu","cse", 480000, 4.5));
    li.add(new Employee(2, "Sudh","ECE", 250000, 4.8));
    li.add(new Employee(3, "Himanshu","cse", 300000, 3.0));
    li.add(new Employee(4, "Raushan","ECE", 400000, 5.0));
    li.add(new Employee(5, "deepak","cse", 350000, 6.0));
    li.add(new Employee(6, "Anikesh","ECE", 200000, 2.0));
    li.add(new Employee(7, "Alok","cse", 600000, 4.7));
    li.add(new Employee(8, "Deptansu","ECE", 890000, 7.0));
    li.add(new Employee(9, "Akhile","cse", 780000, 5.5));
    li.add(new Employee(10, "sukh","ECE", 150000, 1.5));

    // li.stream().filter(x -> x.performanceRating >= 4.0).forEach(System.out::println);
    // li.stream().filter(x-> x.department.equals("cse")).forEach(System.out::println);
    // li.stream().map(x -> x.name).forEach(System.out::println);
    // li.stream().sorted((x1,x2) -> Double.compare(x2.salary, x1.salary)).forEach(System.out::println);
    // Employee ans = li.stream().max((x1, x2) -> Double.compare(x1.performanceRating, x2.performanceRating)).orElse(null);

    // double avgSalary = li.stream().mapToDouble(x -> x.salary).average().orElse(0.0);
    List<Employee> newlist = li.stream().filter(x -> x.salary > 500000).collect(Collectors.toList());
    System.out.println(newlist);
  }
}
