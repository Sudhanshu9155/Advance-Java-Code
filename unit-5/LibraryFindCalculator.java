//*library file calculator
//*Accept issue Date
//*Accept return Date from user
//*Within 15 days you must have to return the book
//*calculate the overdue days and the fine based on:
//!1 . first 5 days fine is 2 rs per day
//!2 . next 5 days fine is 5 rs per day
//!3 . after 10 days fine is 10 rs per day

import java.util.*;
import java.time.*;
import java.time.temporal.*;

public class LibraryFindCalculator {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String d1 = sc.nextLine();
    String d2 = sc.nextLine();

    LocalDate issueDate = LocalDate.parse(d1);
    LocalDate returnDate = LocalDate.parse(d2);

    long daysBetween = ChronoUnit.DAYS.between(issueDate, returnDate);
    long overdueDays = daysBetween - 14;

    if(overdueDays <= 0){
      System.out.println("No fine. Book returned on time.");
    }
    else{
      long fine = 0;
      if(overdueDays <= 5){
        fine = overdueDays * 2;
      }
      else if(overdueDays <= 10){
        fine = (5 * 2) + ((overdueDays - 5) * 5);
      }
      else{
        fine = (5 * 2) + (5 * 5) + ((overdueDays - 10) * 10);
      }
      System.out.println("Fine: Rs " + fine);
    }
  }
}
