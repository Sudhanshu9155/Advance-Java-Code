import java.nio.file.*;
public class CopyOnefileToAnotherFolderAndMove {
  public static void main(String[] args) throws Exception {
		Path source=Paths.get("copy.txt");  //This file must exist
		Path dest=Paths.get("lpu.txt");// this will automatically created

		// Files.copy(source,dest);
    // System.out.println("File copied");
       
       //if copy.txt already exits
      //  Files.copy(source,dest,StandardCopyOption.REPLACE_EXISTING);

      Files.move(source,dest);

  }

}
