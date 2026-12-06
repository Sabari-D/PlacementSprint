import java.util.*;
public class Main{
  public static int maxPermutationValue(int size, String[] arr){
    int maxCount = 0;

    for(int i=0; i<size; i++){
      int count = 0;
      for(char ch : arr[i].toCharArray()){
        char lower = Character.toLowerCase(ch);
        if(lower != 'a' && lower != 'e' && lower != 'i' && lower != 'o' && lower != 'u'){
          count++;
        }
      }
      maxCount = Math.max(maxCount, count);
    }
    if(maxCount == 0){
      return 0;
    }

    int fact = 1;
    for(int i=2; i<=maxCount; i++){
      fact *= i;
    }
    return fact;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int size = scanner.nextInt();
    String[] arr = new String[size];

    for(int i=0; i<size; i++){
      arr[i] = scanner.next();
    }

    int res = maxPermutationValue(size, arr);
    System.out.print(res);
    
  }
}
