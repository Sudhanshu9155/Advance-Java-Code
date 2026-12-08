import java.util.*;
public class FindTheLargestElement {
  public static void main(String[] args) {
    ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,3,4,5));

    int max = arr.stream().reduce(Integer.MIN_VALUE, (acc, curr) -> acc > curr ? acc : curr);
    System.out.println("Largest element: " + max);


    int min = arr.stream().reduce(Integer.MAX_VALUE, (acc, curr) -> acc < curr ? acc : curr);
    System.out.println("Smallest element: " + min);
  }
}
  