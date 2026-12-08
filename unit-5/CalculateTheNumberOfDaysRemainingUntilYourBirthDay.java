import java.time.*;
import java.time.temporal.*;
import java.util.Scanner;

public class CalculateTheNumberOfDaysRemainingUntilYourBirthDay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LocalDate today = LocalDate.now();
        String birthdayInput = sc.nextLine();
        LocalDate birthday = LocalDate.parse(birthdayInput);
        birthday = birthday.withYear(today.getYear());
        if (birthday.isBefore(today)) {
            birthday = birthday.plusYears(1);
        }
        long days = ChronoUnit.DAYS.between(today, birthday);
        System.out.println("Next BirthDay date: " + birthday);
        System.out.println("Days remaining until birthday: " + days);
    }
}
