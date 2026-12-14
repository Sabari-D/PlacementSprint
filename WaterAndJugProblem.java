import java.util.*;
public class Main{
  public static boolean waterAndJug(int x, int y, int target){
    if(target == 0){
      return true;
    }
    if(x+y < target || (x == 0 && y == 0)){
      return false;
    }

    return (target % gcd(x,y) == 0);
  }
  public static int gcd(int a, int b){
    if(b == 0){
      return a;
    }
    return gcd(b, a%b);
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    int x = scanner.nextInt();
    int y = scanner.nextInt();
    int target = scanner.nextInt();

    boolean res = waterAndJug(x, y, target);
    System.out.print(res);
  }
}
