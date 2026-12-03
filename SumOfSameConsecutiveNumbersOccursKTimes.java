import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] arr = new int[size];
        
        for(int i=0; i<size; i++){
            arr[i] = scanner.nextInt();
        }
        
        int k = scanner.nextInt();
        
        
        int totalSum = 0;
        int count = 1;
        
        for(int i=1; i<size; i++){
            if(arr[i] == arr[i-1]){
                count++;
            }else{
                if(count == k){
                    totalSum += arr[i-1]*k;
                }
                count = 1;
            }
        }
        if(size > 0 && count == k){
            totalSum += arr[size-1]*k;
        }
        
        System.out.println(totalSum);
    }
}
