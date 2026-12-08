import java.time.*;
import java.time.format.*;

public class CreateADigitalClock {
  public static void main(String[] args) throws Exception {
    DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm:ss a");
    while(true){
      LocalTime t = LocalTime.now();
      System.out.print("\r" + t.format(f));
      Thread.sleep(1000);
    }
  }
}
