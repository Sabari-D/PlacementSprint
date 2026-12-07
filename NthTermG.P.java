import java.util.*;
public class Main{
  public static long nThTermGP(long a, long r, int n){
    return a * (long) Math.pow(r, n-1);
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    long a = scanner.nextLong();
    long r = scanner.nextLong();
    int n = scanner.nextInt();

    long res = nThTermGP(a, r, n);
    System.out.print(res);
  }
}
