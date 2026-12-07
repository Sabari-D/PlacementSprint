import java.util.*;
public class Main{
  public static int[] findMaxProductPair(int size, int[] arr){
    Set<Integer> set = new HashSet<>();
    int maxProduct = Integer.MIN_VALUE;
    int[] result = new int[0];

    for(int i=0; i<size; i++){
      int current = arr[i];
      int complement = 18 - current;

      if(set.contains(complement) && current != complement){
        int first = Math.max(current, complement);
        int second  = Math.min(current, complement);

        int product = first*second;

        if(product > maxProduct){
          maxProduct = product;
          result = new int[]{first, second};
        }
      }
      set.add(current);
    }
    return result;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];

    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }

    int[] res = findMaxProductPair(size, arr);

    if(res.length == 2){
      System.out.print(res[0]+" "+res[1]);
    }
  }
}
