import java.util.*;
import java.util.stream.*;

class Order1{
  int orderld;
  String customerName;
  String city;
  double amount;

  Order1(int orderld, String customerName, String city, double amount) {
    this.orderld = orderld;
    this.customerName = customerName;
    this.city = city;
    this.amount = amount;
  }

  public String toString() {
    return orderld + " " + customerName + " " + city + " " + amount;

  }
}
public class ExamPrac {
  public static void main(String[] args) {
   ArrayList<Order1> li = new ArrayList<>();
    li.add(new Order1(101, "Rahul", "Ludhiana", 2500.50));
    li.add(new Order1(102, "Aman", "Delhi", 1800.00));
    li.add(new Order1(103, "Priya", "Mumbai", 3200.75));
    li.add(new Order1(104, "Simran", "Chandigarh", 1450.25));
    li.add(new Order1(105, "Arjun", "Amritsar", 2750.00));
    li.add(new Order1(106, "Neha", "Jaipur", 4100.50));
    li.add(new Order1(107, "Karan", "Bengaluru", 2200.00));
    li.add(new Order1(108, "Pooja", "Pune", 3500.75));
    li.add(new Order1(109, "Vikram", "Hyderabad", 1950.00));
    li.add(new Order1(110, "Anjali", "Kolkata", 2850.50));

// li.stream()
//   .filter(x -> x.amount > 2000)
//   .forEach(System.out::println);

  // li.stream().sorted((x1, x2) -> Double.compare(x2.amount, x1.amount)).forEach(System.out::println);

  // li.stream().map(x -> x.customerName).forEach(System.out::println);

  // double sum  = li.stream().mapToDouble(x -> x.amount).reduce(0.0, (a, b) -> a +b);
  // System.out.println(sum);

  // Order1 maxAmount = li.stream().max((x1, x2) -> Double.compare(x1.amount, x2.amount)).orElse(null);

  // System.out.println(maxAmount);

  // Map<String , List<Order1>> map = li.stream().collect(Collectors.groupingBy(x-> x.city));
  // System.out.println(map);

  // List<Order1> newList = li.stream().filter(x -> x.amount > 2000).collect(Collectors.toList());
  // System.out.println(newList);

  li.parallelStream().map(x -> x.customerName).forEach(System.out::println);
  }
}
