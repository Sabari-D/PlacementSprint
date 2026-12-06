import java.util.*;
public class Main{
  public static int countMatchingASCIIchars(int size, int[] arr, String s){
    Set<Integer> set = new HashSet<>();

    for(int val : arr){
      set.add(val);
    }

    int count = 0;

    for(char ch : s.toCharArray()){
      int ascii = (int) ch;

      while(ascii > 0){
        int digit = ascii%10;
        if(set.contains(digit)){
          count++;
          break;
        }
        ascii /= 10;
      }
    }
    return count;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    int[] arr = new int[size];

    for(int i=0; i<size; i++){
      arr[i] = scanner.nextInt();
    }
    String s = scanner.next();

    int res = countMatchingASCIIchars(size, arr, s);
    System.out.print(res);
  }
}
