import java.util.*;
public class Main{
    public static boolean checkUniqueSubArray(int[] arr){
        int size = arr.length; 
        
        for(int i=0; i<size; i++){
            Map<Integer, Integer> map = new HashMap<>();
            int uniqueCount = 0;
            
            for(int j=i; j<size; j++){
                int freq = map.getOrDefault(arr[j], 0);
                map.put(arr[j], freq+1);
                
                
                if(freq == 0){
                    uniqueCount++;
                }else if(freq == 1){
                    uniqueCount--;
                }
                
                if(uniqueCount == 0){
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] arr = new int[size];
        
        for(int i=0; i<size; i++){
            arr[i] = scanner.nextInt();
        }
        
        
        
        boolean res = checkUniqueSubArray(arr);
        for(int val : arr){
            System.out.print(val+" ");
        }
        System.out.println();
        if(res == true){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
}
