import java.util.*;
public class ToCheckNegNoPresentOrNot {
  public static void main(String[] args) {
    List<Integer> list = Arrays.asList(1, 2, 3, -4, 5, 6);  
    boolean ans = list.stream().anyMatch(n -> n<0);
    System.out.println(ans);
  }
}
