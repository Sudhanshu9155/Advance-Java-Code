import java.util.*;
import java.time.*;
import java.time.format.*;

public class DiffrenceBetweenTwoTime {
  public static void main(String[] args){
    LocalTime t1 = LocalTime.of(10, 30, 22);
    LocalTime t2 = LocalTime.of(12, 45, 55);
    Duration d = Duration.between(t1, t2);
    // System.out.println( d.toHours() + " hours and " + d.toMinutes() % 60 + " minutes"+ " and " + d.toSeconds() % 60 + " seconds");
    System.out.println( d.toHours() + " hours and " + d.toMinutesPart() + " minutes"+ " and " + d.toSecondsPart() + " seconds");
  }
}
