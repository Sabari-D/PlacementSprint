import java.util.*;
public class Main{
  public static int longestHarmonicSubstring(String s){
    int n = s.length();
    int maxLen = 0;

    for(int start=0; start < n; start++){
      if(s.charAt(start) != 'a') continue;

      int i = start;
      int endChar = 'b';
      int currLen = 0;

      while(i < n && endChar <= 'z'){
        int blockLen = endChar - 'a' + 1;
        if(i + blockLen > n) break;

        boolean match = true;

        for(int k=0; k<blockLen; k++){
          if(s.charAt(i+k) != (char) ('a'+k)){
              match = false;
              break;
          }
        }
        if(match){
          currLen += blockLen;
          i += blockLen;
          endChar++;
          maxLen = Math.max(maxLen, currLen);
        }else{
          break;
        }
      }
    }
    return maxLen;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    String input = scanner.next();
    int res = longestHarmonicSubstring(input);
    System.out.print(res);
  }
}
