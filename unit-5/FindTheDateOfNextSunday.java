import java.time.*;
public class FindTheDateOfNextSunday {
  public static void main(String[] args) {
    LocalDate today = LocalDate.now();
    DayOfWeek dayOfWeek = today.getDayOfWeek();
    while(dayOfWeek != DayOfWeek.SUNDAY) {
      today = today.plusDays(1);
      dayOfWeek = today.getDayOfWeek();
    }
    System.out.println("The date of the next Sunday is: " + today);
  }
}
