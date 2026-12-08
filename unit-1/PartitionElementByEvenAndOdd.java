import java.util.*;
import java.util.stream.*;

public class PartitionElementByEvenAndOdd {
  public static void main(String[] args) {
    //! WAP to partition the elements by even and odd 
    ArrayList<Integer> list = new ArrayList<>(Arrays.asList(2,4,3,1,7,9,10,17));
    // Map<Boolean, List<Integer>> map = list.stream().collect(Collectors.partitioningBy(n -> n%2 == 0));
    Map<String , List<Integer>> map = list.stream().collect(Collectors.groupingBy(n -> n%2 == 0 ? "Even" : "Odd"));
    System.out.println(map);
  }
}
