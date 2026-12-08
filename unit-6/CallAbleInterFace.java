import java.util.concurrent.*;

class Lpu implements Callable<Integer> {
  public Integer call(){
    int a = 5;
    int b = 6;
    return  a+b;
  }
}

class CallAbleInterFace{
  public static void main(String[] args) throws Exception {
    Lpu obj = new Lpu();
    ExecutorService executor = Executors.newSingleThreadExecutor();
    Future<Integer> future = executor.submit(obj);
    Integer result = future.get();
    System.out.println(result);
  }
}
