import java.util.*;
public class Main{
  public static String dopamineCalculation(int size, int left, int right, int[] arr){
    int currentDopamine = 0;
    int maxDopamine = 0;
    int minDopamine = 0;

    for(int i=0; i<size; i++){
      if(arr[i] >= left && arr[i] <= right){
        currentDopamine++;
      }else{
        currentDopamine--;
      }

    maxDopamine = Math.max(currentDopamine, maxDopamine);
    minDopamine = Math.min(currentDopamine, minDopamine);
    }
    

    return maxDopamine+" "+minDopamine;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int left = scanner.nextInt();
    int right = scanner.nextInt();
    int[] arr = new int[size];
    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }

    String res = dopamineCalculation(size, left, right, arr);
    System.out.print(res);
  }
}
