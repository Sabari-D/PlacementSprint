import java.util.*;
public class Main{
  public static int totalTypingDistance(String s){
    int totalSum = 0;
    for(int i=1; i<s.length(); i++){
      totalSum += Math.abs(s.charAt(i) - s.charAt(i-1));
    }
    return totalSum;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();

    int res = totalTypingDistance(input);
    System.out.print(res);
  }
}
