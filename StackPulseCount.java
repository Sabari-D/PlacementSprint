import java.util.*;
public class Main{
  public static int totalPulseCount(int size, int[] arr){
    Stack<Integer> stack = new Stack<>();

    int totalSkipCount = 0;

    for(int i=0; i<size; i++){
      int current = arr[i];
      int skipCount = 0;
      while(!stack.isEmpty() && current >= stack.peek()){
          stack.pop();
          skipCount++;
      }
      totalSkipCount += skipCount;
      stack.push(current);
    }
    return totalSkipCount;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];
    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }

    int res = totalPulseCount(size, arr);
    System.out.print(res);
  }
}
