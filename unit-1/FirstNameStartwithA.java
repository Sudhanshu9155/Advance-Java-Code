import java.util.*;
import java.util.stream.*;
public class FirstNameStartwithA {
  public static void main(String[] args) {
    ArrayList<String> arr = new ArrayList<>(Arrays.asList("Anil", "Amit", "Ravi", "Suresh", "Asha", "Sunil"));

    // List<String> res = arr.stream().filter(n -> n.startsWith("A")).collect(Collectors.toList());
    String s = arr.stream().filter(n -> n.startsWith("A")).findFirst().orElse(null);

    System.out.println(s);
  }
}
