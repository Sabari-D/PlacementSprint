import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input1 = scanner.next();
    String input2 = scanner.next();

    int[] freq1 = new int[26];
    int[] freq2 = new int[26];

    for(char ch : input1.toCharArray()){
      freq1[ch - 'A']++;
    }

    for(char ch : input2.toCharArray()){
      freq2[ch - 'A']++;
    }

    int cost = 0;
    for(int i=0; i<26; i++){
      if(freq2[i] > freq1[i]){
         cost += (freq2[i] - freq1[i]);
      }
    }
    System.out.print(cost);
  }
}
