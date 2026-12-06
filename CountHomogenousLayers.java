import java.util.*;
public class Main{
  public static int countUniqueLayers(String s){
    int layers = 1;
    int pos = 0;
    int streak = 0;
    int count = 0;

    for(int i=0; i<s.length(); i++){
      if(pos == 0 || s.charAt(i) == s.charAt(i-1)){
        streak++;
      }
      pos++;

      if(pos == layers){
        if(streak == layers){
          count++;
        }
        layers++;
        pos = 0;
        streak = 0;
      }
    }
    return count;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();
    int res = countUniqueLayers(input);
    System.out.print(res);
  }
}
