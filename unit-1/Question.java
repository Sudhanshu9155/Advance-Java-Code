import java.util.*;
import java.util.stream.*;

//! what is stream
//* Stream is a way to easily filter, change, sort, and process data in a collection.*/

class Student{
  String name;
  String dept;

  Student(String name, String dept){
    this.name = name;
    this.dept = dept;
  }

  public String toString(){
    return name;
  }
}
public class Question {
  public static void main(String[] args){
    //!find out the second largest element 

    // List<Integer> li = Arrays.asList(1,2,3,4,5,6);
    // int ans = li.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(-1);
    // System.out.println(ans);


    //! WAP to calculate the sum of squares of even numbers in a list
    // int sum = li.stream().filter(n -> n%2 == 0).map(n -> n*n).reduce(0, (a,b) -> a+b);
    // int sum = li.stream().filter(n -> n%2 == 0).map(n -> n*n).mapToInt(n -> n).sum();
    // System.out.println(sum);

    //! WAP to find the names startwiths capatial A convert it to  uppercase and sort

    // List<String> names = Arrays.asList("ankit", "amit", "rohit", "abhishek", "saurabh");
    // List<String> result = names.stream().filter(n -> n.startsWith("A")).map(n -> n.toUpperCase()).sorted().collect(Collectors.toList());
    // System.out.println(result);

    //! count the name having more than five characters

    // long count = names.stream().filter(n -> n.length() > 5).count();
    // System.out.println(count);

    //! modify every name first character 

    // List<String> res = names.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).collect(Collectors.toList());
    // System.out.println(res);\


      //! tostring methode belongs to object class 

      ArrayList<Student> li = new ArrayList<>();
      li.add(new Student("Ashok", "ECE"));
      li.add(new Student("Rohit", "CSE"));
      li.add(new Student("sita", "ECE"));
      li.add(new Student("Deepak", "CSE"));

      // System.out.println(li);

      Map<String, List<Student>> map = li.stream().collect(Collectors.groupingBy(s -> s.dept));
      System.out.println(map);


      
  }
  
}

