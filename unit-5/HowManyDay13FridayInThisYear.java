import java.util.*;
import java.time.*;

public class HowManyDay13FridayInThisYear {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int year = sc.nextInt();
    int count = 0;
    for (int month = 1; month <= 12; month++) {
      LocalDate date = LocalDate.of(year, month, 13);
      if (date.getDayOfWeek() == DayOfWeek.FRIDAY) {
        System.out.println("Friday the 13th: " + date);
        count++;
      }
    }
    System.out.println("Number of Friday the 13ths in " + year + ": " + count);
  }
}
