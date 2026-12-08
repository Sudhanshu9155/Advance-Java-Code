import java.time.*;
import java.time.temporal.*;

public class UseChronoUnit {
  public static void main(String[] args) {
    LocalDate start = LocalDate.of(2024, 6, 20);
    LocalDate end = LocalDate.of(2026, 12, 30);
    long years = ChronoUnit.YEARS.between(start, end);
    long months = ChronoUnit.MONTHS.between(start, end);
    long days = ChronoUnit.DAYS.between(start, end);
    System.out.println("Years: " + years);
    System.out.println("Months: " + months);
    System.out.println("Days: " + days);
  }
}
