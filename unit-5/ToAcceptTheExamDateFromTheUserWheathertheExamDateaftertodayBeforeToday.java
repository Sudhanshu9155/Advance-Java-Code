import java.util.*;
import java.time.*;
import java.time.format.*;

public class ToAcceptTheExamDateFromTheUserWheathertheExamDateaftertodayBeforeToday {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String inputDate = sc.nextLine();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    LocalDate examDate = LocalDate.parse(inputDate, formatter);
    LocalDate today = LocalDate.now();

    if (examDate.isAfter(today)) {
      System.out.println("The exam date is yet to come.");
    } else if (examDate.isBefore(today)) {
      System.out.println("The exam date is over.");
    } else {
      System.out.println("The exam date is today.");
    }
  }
}
