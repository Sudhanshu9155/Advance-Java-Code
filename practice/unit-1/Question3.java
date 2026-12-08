import java.util.*;
import java.util.stream.*;

class Player{
  int playerId;
  String name;
  String team;
  int runs;
  int wickets;
  Player(int playerId, String name, String team, int runs, int wickets){
    this.playerId = playerId;
    this.name = name;
    this.team = team;
    this.runs = runs;
    this.wickets = wickets;
  }

  public String toString(){
    return playerId+" "+name+" "+team+" "+runs+" "+wickets;
  }
}
public class Question3 {
  public static void main(String[] args) {
    ArrayList<Player> players = new ArrayList<>();
    players.add(new Player(1, "Virat", "India", 12000, 0));
    players.add(new Player(2, "Rohit", "India", 9000, 0));
    players.add(new Player(3, "Smith", "Australia", 8000, 0));
    players.add(new Player(4, "Warner", "Australia", 7000, 0));
    players.add(new Player(5, "Root", "England", 6000, 0));
    players.add(new Player(6, "Stokes", "England", 5000, 50));
    players.add(new Player(7, "Bumrah", "India", 1000, 150));
    players.add(new Player(8, "Starc", "Australia", 2000, 100));
    players.add(new Player(9, "Anderson", "England", 3000, 200));
    players.add(new Player(10, "Shami", "India", 1500, 120));

  //  players.stream().filter(x -> x.runs > 1000).forEach(System.out::println);
  // players.stream().filter(x -> x.wickets > 10).forEach(System.out::println);
  // players.stream().map(x -> x.name).forEach(System.out::println);
  // players.stream().sorted((x1, x2) -> Integer.compare(x2.runs, x1.runs)).forEach(System.out::println);
  // Player p = players.stream().max((x1, x2) -> Integer.compare(x1.runs, x2.runs)).orElse(null);
  // System.out.println(p);

  // int total = players.stream().mapToInt(x -> x.runs).reduce(0,(a, b)-> a+b);
  // System.out.println(total);

  // double average = players.stream().mapToDouble(x -> x.runs).average().orElse(0.0);
  // System.out.println(average); 

  Map<String, List<Player>> grouped = players.stream().collect(Collectors.groupingBy(x -> x.team));

  System.out.println(grouped);
  }
}
