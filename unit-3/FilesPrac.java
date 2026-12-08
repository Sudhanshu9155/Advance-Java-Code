import java.nio.file.*;
//*path
//*paths
//*Files
//!WAP to create a file

public class FilesPrac {
  public static void main(String[] args) throws Exception{
  Path folder = Paths.get("C:/Users/sudha/Downloads/fs/Student");
  if(!Files.exists(folder)){
    Files.createDirectories(folder);
  }
  Path f = Paths.get("C:/Users/sudha/Downloads/fs/lpu.txt");
  if(!Files.exists(f)){
    Files.createFile(f);
  }
  System.out.println("Directory and file Created");

  //*important Path methode
  System.out.println(f.getFileName());
  System.out.println(f.getParent());
  System.out.println(f.getRoot());

  //* How to create a realative path
  Path p1 = Paths.get("lpu.txt");
  // Files.createFile(p1);
  Path p2 = Paths.get("fs", "lpu.txt");
  // Files.createDirectories(p2);
  // Files.createFile(p2);
 
  //* how to convert a relative path to a absolute path */
  p1 = p1.toAbsolutePath();
  System.out.println(p1);

  //* check weather it is file or directory */
  System.out.println(Files.isRegularFile(p1));
  System.out.println(Files.isDirectory(p2));

  //* how to delete a file */
  // Files.delete(p1);

  //*how to delete a file ifExists */
  // Files.deleteIfExists(p1);
  }
}

//! Path is to store the file
//! Paths is to generate a file
  //* Absolute Path :- Paths.get("C:/Users/sudha/Downloads/fs/Student") */
  //*  Relative path :- Paths.get("lpu.txt"), Paths.get("fs", "lpu.txt")*/
