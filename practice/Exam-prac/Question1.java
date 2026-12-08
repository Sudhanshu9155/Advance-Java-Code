// import java.util.*;
// import java.util.stream.*;

// class Patient{
//   int patientId;
//   String name;
//   int age;
//   String disease;
//   double billAmount;

//   Patient(int patientId, String name, int age, String disease , double billAmount){
//     this.patientId = patientId;
//     this.name = name;
//     this.age = age;
//     this.disease = disease;
//     this.billAmount = billAmount;
//   }

//   public String toString(){
//     return patientId + " " + name+ " "+ age+" "+ disease+ " "+ billAmount;
//   }
// }

// public class Question1 {
//   public static void main(String[] args){
//     ArrayList<Patient> li = new ArrayList<>();
//     li.add(new Patient(101, "Sudhanshu", 21, "Illness", 22025.50));
//     li.add(new Patient(102, "Rahul", 68, "Fever", 15000.00));
//     li.add(new Patient(103, "Aman", 30, "Diabetes", 18500.75));
//     li.add(new Patient(104, "Priya", 28, "Migraine", 12500.00));
//     li.add(new Patient(105, "Anjali", 65, "Asthma", 20000.50));
//     li.add(new Patient(106, "Rohit", 42, "Heart Disease", 45000.00));
//     li.add(new Patient(107, "Neha", 24, "Viral Fever", 11000.25));
//     li.add(new Patient(108, "Vikash", 70, "Kidney Stone", 32000.00));
//     li.add(new Patient(109, "Pooja", 31, "Typhoid", 17500.50));
//     li.add(new Patient(110, "Arjun", 27, "Pneumonia", 28000.75));

//     li.stream().filter(x -> x.age > 60 ).forEach(System.out::println);
//     li.stream().filter(x -> x.billAmount > 20000).forEach(System.out::println);
//     li.stream().map(x ->x.name).forEach(System.out::println);
//     li.stream().sorted((x1, x2) ->Double.compare(x2.billAmount, x1.billAmount)).forEach(System.out::println);
//     Patient maxbill = li.stream().max((x1, x2) -> Double.compare(x1.billAmount, x2.billAmount)).orElse(null);
//     System.out.println(maxbill);
//     double total = li.stream().mapToDouble(x -> x.billAmount).reduce(0.0, (a, b) -> a+b);
//     System.out.println(total);
//     double average = li.stream().mapToDouble(x -> x.billAmount).average().orElse(0.0);
//     System.out.println(average);
//     Map<String, List<Patient>> map = li.stream().collect(Collectors.groupingBy(x -> x.disease));
//     System.out.println(map);
//     Map<Boolean, List<Patient>> partition = li.stream().collect(Collectors.partitioningBy(x -> x.billAmount >= 20000));
//     System.out.println(partition);
//   }
// }
