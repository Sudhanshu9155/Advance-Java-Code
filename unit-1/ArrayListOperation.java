import java.util.*;
class ArrayListOperation{
  public static void main(String[] args){
    // ArrayList<Integer> list = new ArrayList<>();
    // list.add(40);
    // list.add(30);

    ArrayList<Integer> list = new ArrayList<>(Arrays.asList(20, 30, 10, 50, 100));

    System.out.println("ArrayList: " + list);

    //!for loop
    for(int i=0;i<list.size(); i++){
      System.out.println("Element at index " + i + ": " + list.get(i));
    }

    //!for-each loop
    for(int ele : list){
      System.out.println("Element: " + ele);
    }

    //!Iterator
    Iterator It = list.iterator();
    while(It.hasNext()){
      System.out.println("Element: " + It.next());
    }

    //!lambda expresssion

    list.forEach(ele -> System.out.println("Element: " + ele));



  }
}