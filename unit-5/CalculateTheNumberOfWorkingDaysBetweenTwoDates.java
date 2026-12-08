import java.time.*;
public class CalculateTheNumberOfWorkingDaysBetweenTwoDates {
  public static void main(String[] args) {
    LocalDate start = LocalDate.of(2026, 1, 1);
    LocalDate end = LocalDate.of(2026, 2, 4);
    int workingDays = 0;
    while(!start.isAfter(end)) {
    // while(start.isBefore(end) || start.isEqual(end)) {
      DayOfWeek dayOfWeek = start.getDayOfWeek();
      if(dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY) {
        workingDays++;
      }
      start = start.plusDays(1);
    }
    System.out.println("Number of working days: " + workingDays);

  }
}
