import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int val = scanner.nextInt();

    while(val >= 10){
      int sum = 0;
      while(val > 0){
        int digit = val % 10;
        sum += digit;
        val /= 10;
      }
      val = sum;
    }
    System.out.print(val);
  }
}
