import java.util.*;
public class Main{
  public static int vowelPermutation(String val){
    int constantCount = 0;

    for(char ch : val.toCharArray()){
      char lower = Character.toLowerCase(ch);
      if(lower >= 'a' && lower <= 'z' && lower != 'a' && lower != 'e' && lower != 'i' && lower != 'o' && lower != 'u'){
        constantCount++;
      }
    }

    if(constantCount == 0){
      return 0;
    }

    int fact = 1;
    for(int i=2; i<=constantCount; i++){
      fact *= i;
    }
    return fact;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();

    int res = vowelPermutation(input);
    System.out.print(res);
  }
}
