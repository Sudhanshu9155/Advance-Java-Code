import java.nio.file.*;
import java.util.*;
// import java.util.stream.*;

public class ToWriteAFile {
  public static void main(String[] args) throws Exception {
    List<String> li = Arrays.asList("Java is a programming language", "Java is a platform", "Java is an island of Indonesia");

    Path p = Paths.get("lpu.txt");
    // Files.write(p, li); //!write the list to the file
    Files.write(p, li, StandardOpenOption.APPEND); //!append the list to the file
  }
}
