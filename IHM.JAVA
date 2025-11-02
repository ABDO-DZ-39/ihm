import java.util.Scanner;

public class RestaurantSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to A&B Jamrah Restaurant!");
        System.out.println("----------------------------------");

        String[] foodNames = {"Pizza", "Burger", "Tacos", "Salad", "Juice"};
        double[] foodPrices = {2500, 1500, 1800, 1300, 800};

        System.out.println("Menu:");
        for (int i = 0; i < foodNames.length; i++) {
            System.out.println((i + 1) + "- " + foodNames[i] + " ..... " + foodPrices[i] + " DA");
        }

        System.out.print("\nHow many items would you like to order? ");
        int n = input.nextInt();

        double total = 0;
        String orderList = "";

        for (int i = 0; i < n; i++) {
            System.out.print("Enter item number: ");
            int item = input.nextInt();

            if (item < 1 || item > foodNames.length) {
                System.out.println("Invalid item number!");
                i--;
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = input.nextInt();

            double price = foodPrices[item - 1] * qty;
            total += price;

            orderList += qty + " x " + foodNames[item - 1] + " = " + price + " DA\n";
        }

        System.out.println("\n========== BILL ==========");
        System.out.println(orderList);
        System.out.println("--------------------------");
        System.out.println("TOTAL TO PAY: " + total + " DA");
        System.out.println("==========================");
        System.out.println("Thank you for visiting A&B Jamrah Restaurant!");
    }
}
