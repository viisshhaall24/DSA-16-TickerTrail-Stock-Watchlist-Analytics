
import java.util.*;

class Module1 {

    static String[] stocks = new String[100];
    static double[] prices = new double[100];
    static int count = 0;

    static HashSet<String> stockSet = new HashSet<>();

    static void addStock(String name, double price) {

        name = name.toUpperCase();

        if (stockSet.contains(name)) {
            System.out.println("Duplicate stock!");
            return;
        }

        if (count == 100 || price < 0) {
            System.out.println("Invalid input!");
            return;
        }

        stocks[count] = name;
        prices[count] = price;

        stockSet.add(name);
        count++;

        System.out.println("Stock added!");
    }

    // Brute force search
    static void bruteForceSearch(String name) {

        for (int i = 0; i < count; i++) {

            if (stocks[i].equals(name.toUpperCase())) {
                System.out.println("Stock found!");
                return;
            }
        }

        System.out.println("Stock not found!");
    }

    // Optimized duplicate/search check
    static void optimizedSearch(String name) {

        if (stockSet.contains(name.toUpperCase()))
            System.out.println("Stock found!");
        else
            System.out.println("Stock not found!");
    }

    // Find highest stock price
    static void highestStock() {

        if (count == 0) {
            System.out.println("No stocks available!");
            return;
        }

        int max = 0;

        for (int i = 1; i < count; i++) {

            if (prices[i] > prices[max])
                max = i;
        }

        System.out.println("Highest stock: " + stocks[max]);
        System.out.println("Price: " + prices[max]);
    }

    static void complexityAnalysis() {

        System.out.println("Brute force search: O(n)");
        System.out.println("HashSet search: O(1) expected");
        System.out.println("Highest price: O(n)");
        System.out.println("Storage space: O(n)");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== TICKERTRAIL =====");
            System.out.println("1. Add Stock");
            System.out.println("2. Brute Force Search");
            System.out.println("3. Optimized Search");
            System.out.println("4. Highest Stock");
            System.out.println("5. Complexity Analysis");
            System.out.println("0. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ticker: ");
                    String name = sc.next();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    addStock(name, price);
                    break;

                case 2:
                    System.out.print("Enter ticker: ");
                    bruteForceSearch(sc.next());
                    break;

                case 3:
                    System.out.print("Enter ticker: ");
                    optimizedSearch(sc.next());
                    break;

                case 4:
                    highestStock();
                    break;

                case 5:
                    complexityAnalysis();
                    break;

            }

        } while (choice != 0);

        sc.close();
    }
}
