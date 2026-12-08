import java.time.*;
import java.time.format.*;

public class CombineTheDateAndTime {
  public static void main(String[] args) {
    LocalDate d = LocalDate.of(2024, 6, 20);
    LocalTime t = LocalTime.of(10, 30, 22);
    LocalDateTime dt = LocalDateTime.of(d, t);
    //create an event after 2 days and 1 hour
    LocalDateTime event = dt.plusDays(2).plusHours(1);
    DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss a");
    System.out.println(event.format(f));
  }
}
