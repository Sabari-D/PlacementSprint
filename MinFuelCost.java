import java.util.*;
public class Main{
  public static int minFuelCost(int n, int p, int q){
    int maxBuses = (n+79)/80;
    int minCost = Integer.MAX_VALUE;

    for(int bus = 0; bus <= maxBuses; bus++){
      int remainingPeople = Math.max(0, n-bus*80);
      int shuttles  = (remainingPeople+7)/8;

      int totalFuels = (bus * p) + (shuttles * q);
      int totalCost = totalFuels * 75;

      minCost = Math.min(totalCost, minCost);
    }
    return minCost;
  }
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int p = scanner.nextInt();
    int q = scanner.nextInt();

    int res = minFuelCost(n, p, q);
    System.out.print(res);
  }
}
