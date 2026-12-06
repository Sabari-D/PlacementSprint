import java.util.*;
public class Main{
  public static int maxOddMinEvenDiff(String input){
    int[] freq = new int[26];

    for(char ch : input.toCharArray()){
      freq[ch - 'a']++;
    }

    int maxOdd = 0;
    int minEven = Integer.MAX_VALUE;

    for(int count : freq){
      if(count % 2 == 0){
        minEven = Math.min(count, minEven);
      }else{
        maxOdd = Math.max(count, maxOdd);
      }
    }

    return Math.abs(maxOdd - minEven);
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();
    
    int res = maxOddMinEvenDiff(input);
    System.out.print(res);
  }
}
