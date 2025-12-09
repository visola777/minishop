import java.util.*;

public class MiniShop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Double> cart = new HashMap<>();

        while (true) {
            System.out.print("cmd(add/list/total/exit): ");
            String c = sc.next();

            if (c.equals("add")) {
                System.out.print("Item name: ");
                String name = sc.next();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                cart.put(name, price);
            }
            else if (c.equals("list")) {
                System.out.println(cart);
            }
            else if (c.equals("total")) {
                double sum = 0;
                for (double p : cart.values()) sum += p;
                System.out.println("Total = " + sum);
            }
            else break;
        }
    }
}
