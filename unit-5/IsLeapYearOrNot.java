import java.time.*;

public class IsLeapYearOrNot {
  public static void main(String[] args) {
    LocalDate d = LocalDate.of(2025, 3, 5);
    // System.out.println(d.isLeapYear());
    if(d.isLeapYear()){
      System.out.println("Is Leap Year");
    }
    else{
      System.out.println("Is Not Leap Year");
    }
  }
}
