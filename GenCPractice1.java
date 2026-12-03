import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] arr = new int[size];
        for(int i=0; i<size; i++){
            arr[i] = scanner.nextInt();
        }
        if(size < 3){
            System.out.print("Invalid input");
            return;
        }
        
        int i=0;
        int j=1;
        int count = 0;
        
        for(int k=2; k<size; k++){
            if(arr[i]+arr[k] == arr[j]){
                count++;
            }
            i++;
            j++;
        }
        System.out.print(count);
    }
}
