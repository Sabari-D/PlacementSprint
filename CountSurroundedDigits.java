import java.util.*;
public class Main{
  public static int countSurroundedDigit(String input){
    int n = input.length();
    int count = 0;
    int i = 0;

    while(i < n){
      if(Character.isDigit(input.charAt(i))){
        int start = i;
        while(i < n && Character.isDigit(input.charAt(i))){
          i++;
        }
        int end = i-1;
      
      if(start > 0 && end < n-1){
        count++;
      }
      }else{
        i++;
      }
    }
    return count;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();

    int res = countSurroundedDigit(input);
    System.out.print(res);
  }
}
