import java.util.*;
import java.util.stream.*;

class student{
  int rollNo;
  String name;
  String course;
  double fee;
  student(int rollNo, String name, String course, double fee){
    this.rollNo = rollNo;
    this.name = name;
    this.course = course;
    this.fee = fee;
  }

  public String toString(){
    return rollNo+" "+name+" "+course+" "+fee;
  }
}
public class Question5 {
  public static void main(String[] args) {
    ArrayList<student> students = new ArrayList<>();
    students.add(new student(1, "Alice", "Java", 1200.50));
    students.add(new student(2, "Bob", "Python", 800.00));
    students.add(new student(3, "Charlie", "JavaScript", 400.75));
    students.add(new student(4, "David", "C++", 150.25));
    students.add(new student(5, "Eve", "Java", 250.00));
    students.add(new student(6, "Frank", "Python", 600.00));
    students.add(new student(7, "Grace", "JavaScript", 300.00));
    students.add(new student(8, "Hannah", "C++", 80.00));
    students.add(new student(9, "Ian", "Java", 50.00));
    students.add(new student(10, "Jack", "Python", 200.00));

    // students.stream().filter(x -> x.course.equals("Java")).forEach(System.out::println);

    // students.stream().filter(x -> x.fee > 500.00).forEach(System.out::println);

    Map<String , List<student>> groupedStudents = students.stream().collect(Collectors.groupingBy(x -> x.course));
    System.out.println(groupedStudents);
  }
}
