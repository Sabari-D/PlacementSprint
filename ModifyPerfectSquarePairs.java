import java.util.*;
public class Main{
  public static String PerfectSquarePairs(String s){
    int n = s.length();
    char[] res = s.toCharArray();

    for(int i=0; i<n; i++){
      char ch = s.charAt(i);
      int pos = ch - 'a' + 1;
      int root = (int) Math.sqrt(pos);

      if(root * root == pos){
        
        char target = (char) ('a' + root - 1);
        boolean leftHand = (i > 0 && s.charAt(i-1) == target);
        boolean rightHand = (i < n-1 && s.charAt(i+1) == target);

        if(!leftHand && !rightHand){
            res[i] = target;
        }
      } 
    }
    return new String(res);
    
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();
    String res = PerfectSquarePairs(input);
    System.out.print(res); 
  }
}
