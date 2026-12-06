import java.util.*;
public class Main{
  public static int validAlphaMappings(String input){

    int size = input.length();

    int count = 0;
    for(int i=0; i<size; i++){
      char ch = input.charAt(i);
      if(ch >= '1' && ch <= '9'){
        count++;
      }
    }

    for(int i=0; i<size-1; i++){
      int twoDigit = (input.charAt(i) - '0') *10 + (input.charAt(i+1) - '0');
      if(twoDigit >= 10 && twoDigit <= 26){
        count++;
      }
    }
    return count;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();

    int res = validAlphaMappings(input);
    System.out.print(res);
  }
}
