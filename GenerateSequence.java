import java.util.*;
public class Main{
  public static int[] generateSequence(int n, int[] arr){

    int[] result = new int[n];
    int limit = Math.min(n, arr.length);

    for(int i=0; i<limit; i++){
      result[i] = arr[i];
    }

    for(int i=6; i<n; i++){
      result[i] = result[i-1]+result[i-2];
    }
    return result;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();

    int[] arr = new int[6];
    for(int i=0; i<arr.length; i++){
      arr[i] = scanner.nextInt();
    }

    int[] res  =  generateSequence(n, arr);
    for(int i=0; i<res.length; i++){
      System.out.print(res[i]+(i<res.length-1 ? " " : ""));
    }
  }
}
