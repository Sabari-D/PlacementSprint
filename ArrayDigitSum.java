import java.util.*;
public class Main{
    private static int digitSum(int val){
        int temp = val;
        int sum = 0;
        while(temp > 0){
            int digit = temp%10;
            sum += digit;
            temp/=10;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        
        for(int i=0; i<size; i++){
            int num = scanner.nextInt();
            
            System.out.print(digitSum(num)+" ");
        }
    }
}
