import java.nio.file.*;
import java.util.stream.*;

public class ToReadAFile  {
  public static void main(String[] args) throws Exception {
    Path p = Paths.get("lpu.txt");
    Stream<String> s = Files.lines(p); //!read the file line by line

    Path p1 = Paths.get("fs");
    Stream<Path> l = Files.list(p1); //!list all the files in the directory
    // Stream<Path> w = Files.walk(p1); //!list all the files in the directory and sub-directory
    // l.filter(x -> Files.isRegularFile(x)).map(x -> x.getFileName().toString()).forEach(System.out::println); //! list all the files in the directory
    // l.filter(x -> Files.isRegularFile(x)).map(x -> x.getFileName().toString().toUpperCase()).forEach(System.out::println); //! list all the files in the directory and convert to upper case

    //  l.filter(x -> Files.isRegularFile(x)).map(x -> x.getFileName().toString().toUpperCase()).filter(x -> x.endsWith(".TXT")).forEach(System.out::println); //! list all the files in the directory and convert to upper case and filter the files which ends with .txt

    

    // l.filter(x -> Files.isDirectory(x)).forEach(System.out::println);


    //!name starts with A
    s.filter(x -> x.startsWith("A")).forEach(System.out::println);
    //!count the number of lines in the file
    // long c = s.count();
    // s.forEach(x -> System.out.println(x));  //!lambda expression
    // System.out.println("Total number of lines in the file: " + c);
    //!which lines contain the word "Java"
    // s.filter(x -> x.contains("java")).forEach(System.out::println);
    // s.close();
  }
}
