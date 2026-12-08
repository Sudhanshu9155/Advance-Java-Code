import java.time.*;

public class UsePeriod {
  public static void main(String[] args) {
    LocalDate start = LocalDate.of(2024, 6, 20);
    LocalDate end = LocalDate.of(2026, 12, 30);
    Period p = Period.between(start, end);
    System.out.println("Period: " + p);
    System.out.println("Years: " + p.getYears());
    System.out.println("Months: " + p.getMonths());
    System.out.println("Days: " + p.getDays());
  }
}
