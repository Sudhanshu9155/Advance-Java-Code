public class MultipleThread {
  static void task1(){
    for(int i=1;i<=500;i++){
      System.out.println("Task 1: " + i);
    }
  }
  static void task2(){
    for(int i='A';i<='Z';i++){
      System.out.println("Task 2: " + (char)i);
    }
  }

  public static void main(String[] args) throws Exception {
    Thread t1 = new Thread(() -> task1());
    Thread t2 = new Thread(() -> task2());
    t1.start();
    t1.join(); // Wait for t1 to finish before starting t2
    t2.start();
  }
}
