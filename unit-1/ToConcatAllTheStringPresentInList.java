import java.util.*;
public class ToConcatAllTheStringPresentInList {
  public static void main(String[] args) {
    ArrayList<String> arr = new ArrayList<>(Arrays.asList("Hello", "World", "Java", "Stream"));
    String result = arr.stream().reduce("", (a, b) -> a + b);
    System.out.println("Concat String: " + result);
  }
}
