import java.util.*;
public class Main{
  public static String maxFreqPair(String sentence){

    String[] words = sentence.trim().split("\\s+");
    Map<String, Integer> freq = new LinkedHashMap<>();
    int maxFreq = 0;

    for(String word : words){
      String pair = ""+word.charAt(0)+word.charAt(word.length() - 1);
      int count = freq.getOrDefault(pair, 0)+1;
      freq.put(pair, count);

      if(count > maxFreq){
      maxFreq = count;
      }
    }

    

    StringBuilder res = new StringBuilder();
    for(Map.Entry<String, Integer> entry : freq.entrySet()){
       if(entry.getValue() == maxFreq){
         if(res.length() > 0){
           res.append(" ");
         }
         res.append(entry.getKey());
       }
       
    }
    return res.toString();
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String sentence = scanner.nextLine();

    String res = maxFreqPair(sentence);
    System.out.print(res);
  }
}
