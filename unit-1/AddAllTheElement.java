import java.util.*;
class AddAllTheElement{
  public static void main(String[] args){

    ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,3,4,5));
    // int sum = arr.stream().reduce(0,(a, b) -> a+b);
    // System.out.println(sum);

    int sum = arr.stream().mapToInt(n->n).sum();
    int max = arr.stream().mapToInt(n->n).max().orElse(0);
    int min = arr.stream().mapToInt(n->n).min().orElse(0);
    double avg = arr.stream().mapToInt(n->n).average().orElse(0.0);

    System.out.println("Sum of all the elements: " + sum);
    System.out.println("Max of all the elements: " + max);  
    System.out.println("Min of all the elements: " + min);
    System.out.println("Average of all the elements: " + avg);

  }
}