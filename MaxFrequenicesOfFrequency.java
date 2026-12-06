import java.util.*;
public class Main{
  public static int maxFreqOfFreq(int size, String input){

      int[] freq = new int[26];
      for(char ch : input.toCharArray()){
           freq[ch - 'A']++;
      }

      Map<Integer, Integer> map =  new HashMap<>();
      for(int val :  freq){
        if(val > 0){
          map.put(val, map.getOrDefault(val, 0)+1);
        }
      }

      int maxOccurrence = 0;
      int resultFreq = Integer.MAX_VALUE;

      for(Map.Entry<Integer, Integer> entry : map.entrySet()){
        int occurrence = entry.getValue();
        int frequency = entry.getKey();
        if(occurrence > maxOccurrence || (occurrence == maxOccurrence && frequency < resultFreq)){
            maxOccurrence = occurrence;
            resultFreq = frequency;
        }
      }
      return resultFreq;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    String input = scanner.next();

    int res = maxFreqOfFreq(size, input);
    System.out.print(res);
  }
}
