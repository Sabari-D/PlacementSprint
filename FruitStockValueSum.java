import java.util.*;

public class Main {
    public static int totalStockValue(String s) {
        if (s == null || s.trim().isEmpty()) {
            return 0;
        }

        int totalValue = 0;
        String[] products = s.split(";");

        for (String product : products) {
            if (product.trim().isEmpty()) continue;

            String[] parts = product.split(":");
            int price = Integer.parseInt(parts[1].trim());
            int quantity = Integer.parseInt(parts[2].trim());

            totalValue += price * quantity;
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();

        System.out.println(totalStockValue(s));
    }
}
