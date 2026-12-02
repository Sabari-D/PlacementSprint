import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];

    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }

    int count = 0;
    int maxLen = 0;

    for(int val : arr){
      if(val == 1){
        count++;
        maxLen = Math.max(maxLen, count);
      }else{
        count = 0;
      }
    }

    System.out.print(maxLen);
  }
}
