import java.util.*;
public class Main{
  public static int[] countGreaterSensor(int n, int[] arr){
    int[] result = new int[n];

    if(n <= 1){
      return result;
    }

    for(int i=0; i<n; i++){
      int left = arr[(i-1+n)%n];
      int right = arr[(i+1)%n];
      int count = 0;

      if(left > arr[i])count++;
      if(right > arr[i]) count++;

      result[i] = count;
    }
    return result;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];

    for(int i=0; i<size; i++){
      arr[i]=scanner.nextInt();
    }
    int[]res = countGreaterSensor(size, arr);
    for(int i=0; i<res.length; i++){
      System.out.print(res[i]+(i<res.length-1 ? " ":""));
    }
  }
}
