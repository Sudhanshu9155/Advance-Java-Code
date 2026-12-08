import java.util.concurrent.*;

class SumTask extends RecursiveTask<Integer>{
  int start;
  int end;
  SumTask(int s, int e){
    start = s;
    end = e;
  }

  public Integer compute(){
    if(start == end){
      return start;
    }
    int mid = (start+end)/2;
    SumTask left = new SumTask(start, mid);
    SumTask right = new SumTask(mid+1, end);
    left.fork();
    int rightrs = right.compute(); 
    int leftrs = left.join();
    return  leftrs+rightrs;
  }
}

public class addOneToN {
    public static void main(String[] args) {
      ForkJoinPool pool = new ForkJoinPool();
      SumTask task = new SumTask(1, 10);
      int result = pool.invoke(task);
      System.out.println(result);
  }
}
