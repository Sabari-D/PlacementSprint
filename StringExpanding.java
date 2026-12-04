import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        
        int[] freq = new int[26];
        StringBuilder sb = new StringBuilder();
        
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            int ind = ch - 'a';
            
            
            if(freq[ind] == 0){
                freq[ind] = i+1;
            }
        
        int count = freq[ind];
        
        for(int j=0; j<count; j++){
            sb.append(ch);
        }
        
        if(i < s.length()-1){
            sb.append("-");
        }
        }
        System.out.print(sb.toString());
    }
}
