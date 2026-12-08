import java.util.*;
import java.time.*;
import java.time.format.*;

public class DigitalClock {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    DateTimeFormatter f1 = DateTimeFormatter.ofPattern("HH:mm");
    LocalTime t = LocalTime.parse(s, f1);
    DateTimeFormatter f2 = DateTimeFormatter.ofPattern("HH:mm:ss a");
    System.out.println(t.format(f2));
  }
}
