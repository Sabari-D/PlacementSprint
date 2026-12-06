import java.util.*;
public class Main{
  public static int optimumTime(int size, int n, int[] arr){
      int singleDynamicMode = 0;
      int doubleDynamicMode = 0;

      for(int i=0; i<size; i++){
        singleDynamicMode += (arr[i] + n - 1)/n;
        doubleDynamicMode = Math.max(doubleDynamicMode, arr[i]);
      }

      return Math.min(singleDynamicMode, doubleDynamicMode);
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int n = scanner.nextInt();
     
    int[] arr = new int[size];
    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }

    int res = optimumTime(size, n, arr);
    System.out.print(res);
  }
}
