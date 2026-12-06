import java.util.*;
public class Main{
  public static int countWrappedItems(String s){
    int count = 0;
    int n = s.length();

    for(int i=1; i<n-1; i++){
      char ch = s.charAt(i);
      char left = s.charAt(i-1);
      char right = s.charAt(i+1);

      if(Character.isLowerCase(ch) && Character.isDigit(left) && Character.isDigit(right)){
        count++;
      }
    }
    return count;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();
    int res = countWrappedItems(input);
    System.out.print(res);
  }
}
