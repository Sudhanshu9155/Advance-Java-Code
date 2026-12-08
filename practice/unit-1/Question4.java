import java.util.*;
import java.util.stream.*;

class Product{
  int productId;
  String productName;
  String category;
  double price;
  Product(int productId, String productName, String category, double price){
    this.productId = productId;
    this.productName = productName;
    this.category = category;
    this.price = price;
  }

  public String toString(){
    return productId+" "+productName+" "+category+" "+price;
  }
}
public class Question4 {
  public static void main(String[] args) {
    ArrayList<Product> products = new ArrayList<>();
    products.add(new Product(1, "Laptop", "Electronics", 1200.50));
    products.add(new Product(2, "Smartphone", "Electronics", 800.00));
    products.add(new Product(3, "Tablet", "Electronics", 400.75));
    products.add(new Product(4, "Headphones", "Accessories", 150.25
));
    products.add(new Product(5, "Smartwatch", "Accessories", 250.00
));
    products.add(new Product(6, "Camera", "Electronics", 600.00
));
    products.add(new Product(7, "Monitor", "Electronics", 300.00
));
    products.add(new Product(8, "Keyboard", "Accessories", 80.00));
    products.add(new Product(9, "Mouse", "Accessories", 50.00));
    products.add(new Product(10, "Printer", "Electronics", 200.00));  

    // products.stream().filter(x -> x.price > 500.00).forEach(System.out::println);

    // products.stream().filter(x -> x.category.equals("Electronics")).forEach(System.out::println);

  //  products.stream().map(x -> x.productName.toUpperCase()).forEach(System.out::println);

  // products.stream().sorted((x1, x2) -> Double.compare(x2.price, x1.price)).forEach(System.out::println);

  // Product p =products.stream().min((x1, x2)-> Double.compare(x1.price, x2.price)).orElse(null);
  // System.out.println(p);

  // double total = products.stream().mapToDouble(x -> x.price).reduce(0, (a, b)-> a+b);
  // System.out.println(total);

  // Map<String, List<Product>> groupBYCategory = products.stream().collect(Collectors.groupingBy(x -> x.category));
  // System.out.println(groupBYCategory);

  Map<Boolean, List<Product>> partitioned = products.stream().collect(Collectors.partitioningBy(x -> x.price >= 500.00 ));
  System.out.println(partitioned);

  }
}
