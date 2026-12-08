import java.util.*;
import java.util.stream.*;

public class StreamOperation {
  public static void main(String[] args) {
    // ArrayList<Integer> list = new ArrayList<>(Arrays.asList(20, 30, 10, 50, 100));

    // list.stream().forEach(System.out::println);

    // list.stream().forEach(ele -> System.out.println("Element: " + ele));

    // list.stream().filter((n)-> n%3==0).forEach(System.out::println);

    // list.stream().filter((n) -> n % 3 == 0).map((n) -> n * 2).forEach(System.out::println);

    // list.stream().sorted().forEach(System.out::println);

    // list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

    // List<Integer> newList = list.stream().map((n) -> n * 2).collect(Collectors.toList());

    // System.out.println("New List: " + newList);



    // ArrayList<String> str = new ArrayList<>(Arrays.asList("java", "python", "c++", "javascript", "ruby"));

    // str.stream().map((n) -> n.toUpperCase()).forEach(System.out::println);

  //  str.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase()).forEach(System.out::println);


  ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(20,12,13,14,56,63));

  List<Integer> res = arr.stream().filter(n -> n>20).collect(Collectors.toList());
  // convert stream back to ArrayList
  ArrayList<Integer> result = arr.stream().filter(n -> n>20).collect(Collectors.toCollection(ArrayList::new));
  System.out.println(result);



  }
}
