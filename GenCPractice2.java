import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String[] words = {"abcd","dcba","cde","edc"};
        
        Set<String> set = new HashSet<>();
        
        for(int i=0; i<words.length; i++){
            char[] temp = words[i].toCharArray();
            Arrays.sort(temp);
            set.add(new String(temp));
        }
        System.out.print(set.size());
    }
}
