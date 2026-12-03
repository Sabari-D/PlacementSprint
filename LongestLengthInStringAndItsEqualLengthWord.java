import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        
        String[] words = input.trim().split("[\\s.]+");
        
        
        int maxLen = 0;
        for(String word : words){
            if(word.length() > maxLen){
                maxLen = word.length();
            }
        }
        
        System.out.println("MaxLen is : "+maxLen);
        System.out.print("Words with length "+maxLen+" are : ");
        
        for(String word : words){
            if(word.length() == maxLen && maxLen > 0){
                System.out.print(word+" ");
            }
        }
    }
}
