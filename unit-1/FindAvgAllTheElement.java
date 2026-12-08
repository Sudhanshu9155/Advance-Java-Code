import java.util.*;
public class FindAvgAllTheElement {
  public static void main(String[] args){
    ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,3,4,5));
    // int sum = arr.stream().reduce(0,(a, b) -> a+b);
    // double avg = (double)sum/arr.size();
    // System.out.println("Average of all the elements: " + avg);

    double avg = arr.stream().mapToInt(n->n).average().orElse(0.0);
    System.out.println("Average of all the elements: " + avg);
  }
}
