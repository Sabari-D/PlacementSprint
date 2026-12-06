import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int[] arr = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer :: parseInt)
                .toArray();


    int size = arr.length;
    int count = 0;

    for(int i=0; i<=size-3; i++){
      if(arr[i]+arr[i+2] == arr[i+1]){
        count++;
      }
    }
    System.out.print(count);
  }
}
