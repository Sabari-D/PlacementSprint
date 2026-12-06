import java.util.*;
public class Main{
  public static int countDistinctBark(String s){
    Set<String> set = new HashSet<>();
    String[] words = s.split("\\.");

    for(String word : words){
      if(!word.isEmpty()){
        set.add(word);
      }
    }
    return set.size();
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String s = scanner.next();
    int res = countDistinctBark(s);
    System.out.print(res);
  }
}
