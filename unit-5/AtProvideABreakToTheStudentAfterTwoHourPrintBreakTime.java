import java.util.*;
import java.time.*;
import java.time.format.*;

public class AtProvideABreakToTheStudentAfterTwoHourPrintBreakTime {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    DateTimeFormatter f1 = DateTimeFormatter.ofPattern("HH:mm");
    LocalTime t = LocalTime.parse(s, f1);
    LocalTime breakTime = t.plusHours(2);
    LocalTime EnterExamTime = t.minusMinutes(13);
    DateTimeFormatter f2 = DateTimeFormatter.ofPattern("HH:mm:ss a");
    System.out.println(breakTime.format(f2));
    System.out.println(EnterExamTime.format(f2));

    // LocalDateTime currentDateTime = LocalDateTime.now();
    // System.out.println(currentDateTime);
  }
}
 