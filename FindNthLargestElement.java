import java.util.*;
public class Main{
  public static int findNthLargest(int input1, int input2, int[] arr){
    Arrays.sort(arr);
    return arr[input1 - input2];
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int input1 = scanner.nextInt();
    int input2 = scanner.nextInt();
    int[] arr = new int[input1];
    for(int i=0; i<input1; i++){
      arr[i] = scanner.nextInt();
    }

    int res = findNthLargest(input1, input2, arr);
    System.out.print(res);
  }
}
