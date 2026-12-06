import java.util.*;
public class Main{
  public static int minConversion(String s){
    int startWithX = 0;
    int startWithY = 0;

    for(int i=0; i<s.length(); i++){
       char ch = s.charAt(i);

       char expectedX = (i%2 == 0) ? 'X' : 'Y';
       char expectedY = (i%2 == 0) ? 'Y' : 'X';

       if(ch != expectedX){
           startWithX++;
       }else{
           startWithY++;
       }
    }
    return Math.min(startWithX, startWithY);
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();
    int res = minConversion(input);
    System.out.print(res);
  }
}
