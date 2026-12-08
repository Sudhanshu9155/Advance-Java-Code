import java.util.*;

public class TheChoiceOfLangFromUserAndDisplay {
  public static void main(String[] args) {
    System.out.println("Enter your choice of language (1 for English, 2 for Spanish, 3 for French):");
    Scanner sc = new Scanner(System.in);
    int choice = sc.nextInt();
    Locale l;
    if(choice == 1){
      l = Locale.of("en");
    } else if(choice == 2){
      l = Locale.of("hi");
    } else if(choice == 3){
      l = Locale.of("fr");
    } else {
      System.out.println("Invalid choice. Defaulting to English.");
      l = Locale.of("en");
    }

    ResourceBundle rb = ResourceBundle.getBundle("Messages", l);
    System.out.println(rb.getString("welcome"));
    System.out.println(rb.getString("login"));
    System.out.println(rb.getString("logout"));

  }
}
