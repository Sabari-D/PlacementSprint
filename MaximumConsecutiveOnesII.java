import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];

    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }

    int zeroCount = 0;
    int left = 0;
    int maxLen = 0;

    for(int right=0; right<size; right++){
      if(arr[right] == 0){
        zeroCount++;
      }

      while(zeroCount > 1){
          if(arr[left] == 0){
            zeroCount--;
          }
          left++;
      }

      maxLen = Math.max(maxLen, right-left+1);
    }
    System.out.print(maxLen);
  }
}
