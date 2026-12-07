import java.util.*;
public class Main{
  public static int fellisFunction(int val){
    if(val == 0 || val == 1){
      return 1;
    }

    long MOD = 1000000007;
    long prev2 = 1;
    long prev1 = 1;

    for(int i=2; i<=val; i++){
      long current = (prev1 + (7*prev2) % MOD + (i/4)) % MOD;
      prev2 = prev1;
      prev1 = current;
    }

    return (int) prev1;
  }
  public static void main(String[] args){
    Scanner scanner =new Scanner(System.in);
    int n = scanner.nextInt();

    int res = fellisFunction(n);
    System.out.print(res);
  }
}
