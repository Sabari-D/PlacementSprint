import java.util.*;
public class Main{
  public static int fairSplit(int size, int[] arr){
    int totalSum = 0;
    for(int val : arr){
      totalSum += val;
    }

    int leftSum = 0;
    int fairCount = 0;

    for(int i=0; i<size-1; i++){
      leftSum += arr[i];
      int rightSum = totalSum - leftSum;

      if(Math.abs(leftSum - rightSum) % 2 == 0){
        fairCount++;
      }
    }
    return fairCount;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];

    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }

    int res = fairSplit(size, arr);
    System.out.print(res);
  }
}
