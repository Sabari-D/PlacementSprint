import java.util.*;
public class Main{
    public static String getCalendar(int s, int c){
        if(c < s){
            return "";
        }
        
        int diff = c - s;
        int Fblock = diff/10;
        int Sblock = diff%10;
        
        char baseChar = (char) ('a' + (Fblock % 26));
        
        char resultChar = (Sblock < 5) ? baseChar : Character.toUpperCase(baseChar);
        
        return String.valueOf(resultChar);
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int input1 = scanner.nextInt();
        int input2 = scanner.nextInt();
        
        String res = getCalendar(input1, input2);
        System.out.print(res);
    }
}
