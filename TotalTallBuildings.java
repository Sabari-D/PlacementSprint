import java.util.*;
public class Main{
  public static int totalTallBuilding(int size, int[] arr, int d){
    
    int totalSum = 0;

    for(int i=0; i<size; i++){
      boolean leftOk = (i-d) < 0 || (arr[i] > arr[i-d]);
      boolean rightOk = (i+d) >= size || (arr[i] > arr[i+d]);

      if(rightOk && leftOk){
          totalSum += arr[i];
      }
    }
    return totalSum;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];

    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }
    int d = scanner.nextInt();
    int res = totalTallBuilding(size, arr, d);
    System.out.print(res);
  }
}
