import java.util.*;
public class Main{
  public static int waiveLoan(int n, int[][] mtrx){

    Map<Integer, Integer> map =  new HashMap<>();

    for(int i=0; i<n; i++){
      for(int j=0; j<n; j++){
         int val = mtrx[i][j];
         if(val > 0){
          map.put(val, map.getOrDefault(val, 0)+1);
         }
      }
    }

    int uniqueMin = Integer.MAX_VALUE;
    for(Map.Entry<Integer, Integer> entry : map.entrySet()){
      if(entry.getValue() == 1  && entry.getKey() < uniqueMin){
        uniqueMin = entry.getKey();
      }
    }

    return uniqueMin == Integer.MAX_VALUE ? -1 : uniqueMin;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();

    int[][] mtrx = new int[n][n];

    for(int i=0; i<n; i++){
      for(int j=0; j<n; j++){
          mtrx[i][j] = scanner.nextInt();
      }
    }

    int res = waiveLoan(n, mtrx);
    System.out.print(res);
  }
}
