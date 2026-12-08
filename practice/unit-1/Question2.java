import java.util.*;
import java.util.stream.*;


class Order {
  int orderId;
  String customerName;
  String product;
  double amount;
  String status;
  Order(int orderId, String customerName, String product, double amount, String status) {
    this.orderId = orderId;
    this.customerName = customerName;
    this.product = product;
    this.amount = amount;
    this.status = status;
  }

  public String toString() {
    return orderId + " " + customerName + " " + product + " " + amount + " " + status;
  }

}
public class Question2 {
  public static void main(String[] args) {
    ArrayList<Order> orders = new ArrayList<>();
    orders.add(new Order(1, "Alice", "Laptop", 1200.50, "Shipped"));
    orders.add(new Order(2, "Bob", "Smartphone", 800.00
, "Pending"));
    orders.add(new Order(3, "Charlie", "Tablet", 400.75, "Delivered"));
    orders.add(new Order(4, "David", "Headphones", 150.25 , "Shipped"));
    orders.add(new Order(5, "Eve", "Smartwatch", 250.00, "Pending"));
    orders.add(new Order(6, "Frank", "Camera", 600.00, "Delivered"));
    orders.add(new Order(7, "Grace", "Monitor", 300.00, "Shipped"));
    orders.add(new Order(8, "Hannah", "Keyboard", 80.00 , "Pending"));
    orders.add(new Order(9, "Ian", "Mouse", 50.00, "Delivered"));
    orders.add(new Order(10, "Jack", "Printer", 200.00, "Shipped"));


    // orders.stream().filter(x -> x.amount > 300.00).forEach(System.out::println);

    // orders.stream().filter(x -> x.status.equals("Delivered")).forEach(System.out::println);

    // orders.stream().map(x -> x.customerName).forEach(System.out::println);

    // orders.stream().sorted((x1, x2) -> Double.compare(x1.amount, x2.amount)).forEach(System.out::println);

    //! sum of amount of all orders by using reduce method
    // double totalAmount = orders.stream().mapToDouble(x -> x.amount).reduce(0.0, (a, b) -> a + b);
    // System.out.println("Total amount of all orders: " + totalAmount);

    // Order maxAmount = orders.stream().max((x1, x2) -> Double.compare(x1.amount, x2.amount)).orElse(null);

    // System.out.println(maxAmount);

    // ! Group orders according to their status.

    // Map<String, List<Order>> groupedOrders = orders.stream().collect(Collectors.groupingBy(x -> x.status));
    // System.out.println(groupedOrders);

    List newList = orders.stream().filter(x -> x.amount > 500.00).sorted((x1,x2) ->Double.compare(x2.amount, x1.amount)).collect(Collectors.toList());
    System.out.println(newList);
  }
}
