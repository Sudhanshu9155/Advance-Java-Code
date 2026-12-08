import java.time.*;
import java.time.format.*;
public class ToDisplayTheCurrentTimeofIndiaAndLondon {
  public static void main(String[] args){
    // ZoneId indiaZone = ZoneId.of("Asia/Kolkata");
    // ZoneId londonZone = ZoneId.of("Europe/London");
    // LocalTime indiaTime = LocalTime.now(indiaZone);
    // LocalTime londonTime = LocalTime.now(londonZone);
    ZonedDateTime indiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
    ZonedDateTime londonTime = ZonedDateTime.now(ZoneId.of("Europe/London"));
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss a");
    System.out.println("Current time in India: " + indiaTime.format(formatter));
    System.out.println("Current time in London: " + londonTime.format(formatter));
  }
}
