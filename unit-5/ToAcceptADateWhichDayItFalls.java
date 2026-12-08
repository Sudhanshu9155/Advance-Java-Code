import java.time.*;
import java.util.*;
import java.time.format.*;

class ToAcceptADateWhichDayItFalls{
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    String inputDate = sc.nextLine();
    // LocalDate date = LocalDate.parse(inputDate);
    DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    LocalDate date = LocalDate.parse(inputDate, f);
    DayOfWeek dayOfWeek = date.getDayOfWeek();
    // System.out.println("The date " + date.format(f) + " falls on a " + dayOfWeek);
    if(dayOfWeek == DayOfWeek.SUNDAY){
      System.out.println("The date " + date.format(f) + " falls on a Sunday.");
    }
    else{
      System.out.println("The date " + date.format(f) + " does not fall on a Sunday.");
    }

    System.out.println(date.getDayOfMonth());
    System.out.println(date.getDayOfYear());
    System.out.println(date.getDayOfWeek());
  }
} 