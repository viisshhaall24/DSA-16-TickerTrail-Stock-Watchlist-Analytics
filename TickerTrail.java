

import java.util.*;

public class TickerTrail {

    static String[] ticker = new String[100];
    static double[] price = new double[100];
    static int[] quantity = new int[100];
    static double[] prefixSum = new double[101];

    static int count = 0;

    static HashSet<String> stockSet = new HashSet<>();
    static HashMap<String, Integer> stockIndex = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add stock
    static void addStock(String symbol, double p, int q) {

        symbol = symbol.toUpperCase();

        // Duplicate detection
        if (stockSet.contains(symbol)) {
            System.out.println("Stock already exists!");
            return;
        }

        if (count == 100 || p < 0 || q <= 0) {
            System.out.println("Invalid stock details!");
            return;
        }

        ticker[count] = symbol;
        price[count] = p;
        quantity[count] = q;

        stockSet.add(symbol);
        stockIndex.put(symbol, count);

        count++;

        updatePrefixSum();

        System.out.println("Stock added successfully!");
    }

    // Display stocks
    static void displayStocks() {

        if (count == 0) {
            System.out.println("Watchlist is empty!");
            return;
        }

        System.out.println("\nTicker\tPrice\tQuantity\tValue");

        for (int i = 0; i < count; i++) {
            System.out.println(
                ticker[i] + "\t" +
                price[i] + "\t" +
                quantity[i] + "\t\t" +
                price[i] * quantity[i]
            );
        }
    }

    // Recursive portfolio calculation
    static double calculateTotal(int index) {

        if (index == count)
            return 0;

        return price[index] * quantity[index]
                + calculateTotal(index + 1);
    }

    // Find highest-priced stock
    static void highestStock() {

        if (count == 0) {
            System.out.println("No stocks available!");
            return;
        }

        int max = 0;

        for (int i = 1; i < count; i++) {
            if (price[i] > price[max]) {
                max = i;
            }
        }

        System.out.println("Highest stock: " + ticker[max]);
        System.out.println("Price: " + price[max]);
        System.out.println("Highest holding value: " + recursiveHighest(0, 0));
    }

    // Search stock using HashMap
    static void searchStock(String symbol) {

        symbol = symbol.toUpperCase();

        if (stockIndex.containsKey(symbol)) {

            int i = stockIndex.get(symbol);

            System.out.println("Stock found!");
            System.out.println("Ticker: " + ticker[i]);
            System.out.println("Price: " + price[i]);
            System.out.println("Quantity: " + quantity[i]);

        } else {
            System.out.println("Stock not found!");
        }
    }

    // Update prefix sums
    static void updatePrefixSum() {

        prefixSum[0] = 0;

        for (int i = 0; i < count; i++) {
            prefixSum[i + 1] =
                prefixSum[i] + price[i] * quantity[i];
        }
    }

    // Range portfolio value
    static void rangeTotal(int left, int right) {

        if (left < 0 || right >= count || left > right) {
            System.out.println("Invalid range!");
            return;
        }

        double total =
            prefixSum[right + 1] - prefixSum[left];

        System.out.println("Range portfolio value: " + total);
    }

    // Two-pointer: find two stocks with target price sum
    static void pairSum(double target) {

        if (count < 2) {
            System.out.println("Not enough stocks!");
            return;
        }

        int[] sorted = new int[count];

        for (int i = 0; i < count; i++)
            sorted[i] = i;

        // Sort indices by price
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (price[sorted[i]] > price[sorted[j]]) {
                    int temp = sorted[i];
                    sorted[i] = sorted[j];
                    sorted[j] = temp;
                }
            }
        }

        int left = 0;
        int right = count - 1;

        while (left < right) {

            double sum =
                price[sorted[left]] + price[sorted[right]];

            if (Math.abs(sum - target) < 0.000001) {

                System.out.println(
                    ticker[sorted[left]] + " + " +
                    ticker[sorted[right]] + " = " + sum
                );
                return;

            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("No matching pair found!");
    }

    // Sliding window: maximum holding value
    static void maximumWindow(int window) {

        if (window <= 0 || window > count) {
            System.out.println("Invalid window size!");
            return;
        }

        double sum = 0;

        for (int i = 0; i < window; i++)
            sum += price[i] * quantity[i];

        double maximum = sum;
        int start = 0;

        for (int i = window; i < count; i++) {

            sum += price[i] * quantity[i];
            sum -= price[i - window] * quantity[i - window];

            if (sum > maximum) {
                maximum = sum;
                start = i - window + 1;
            }
        }

        System.out.println("Maximum window value: " + maximum);

        System.out.println("Stocks:");

        for (int i = start; i < start + window; i++)
            System.out.println(ticker[i]);
    }

    // Recursive stock count
    static int countStocks(int index) {

        if (index == count)
            return 0;

        return 1 + countStocks(index + 1);
    }

    // Recursive highest value
    static double recursiveHighest(int index, double maximum) {

        if (index == count)
            return maximum;

        double value = price[index] * quantity[index];

        return recursiveHighest(
            index + 1,
            Math.max(maximum, value)
        );
    }

    // Fibonacci for recursive demonstration
    static int fibonacci(int n) {

        if (n <= 1)
            return n;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Palindrome check using two pointers
    static boolean isPalindrome(String text) {

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {

            if (text.charAt(left) != text.charAt(right))
                return false;

            left++;
            right--;
        }

        return true;
    }

    // Display complexity information
    static void showAnalysis() {

        System.out.println("\n--- Performance Information ---");
        System.out.println("HashSet duplicate check: O(1) expected");
        System.out.println("HashMap stock search: O(1) expected");
        System.out.println("Portfolio calculation: O(n)");
        System.out.println("Highest stock search: O(n)");
        System.out.println("Prefix sum range query: O(1)");
        System.out.println("Two-pointer search: O(n) after sorting");
        System.out.println("Sliding window: O(n)");
        System.out.println("Recursive count: O(n)");
        System.out.println("Recursive stack space: O(n)");
    }

    // Main menu
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== TICKERTRAIL ==========");
            System.out.println("1. Add Stock");
            System.out.println("2. Display Watchlist");
            System.out.println("3. Calculate Portfolio Value");
            System.out.println("4. Find Highest Priced Stock");
            System.out.println("5. Search Stock");
            System.out.println("6. Count Stocks");
            System.out.println("7. Find Range Portfolio Value");
            System.out.println("8. Find Pair of Stocks");
            System.out.println("9. Find Maximum Window Value");
            System.out.println("10. Check Palindrome");
            System.out.println("11. Fibonacci Calculation");
            System.out.println("12. Performance Information");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ticker: ");
                    String symbol = sc.next();

                    System.out.print("Enter price: ");
                    double p = sc.nextDouble();

                    System.out.print("Enter quantity: ");
                    int q = sc.nextInt();

                    addStock(symbol, p, q);
                    break;

                case 2:
                    displayStocks();
                    break;

                case 3:
                    System.out.println(
                        "Total Portfolio Value: " +
                        calculateTotal(0)
                    );
                    break;

                case 4:
                    highestStock();
                    break;

                case 5:
                    System.out.print("Enter ticker to search: ");
                    searchStock(sc.next());
                    break;

                case 6:
                    System.out.println(
                        "Total Stocks: " + countStocks(0)
                    );
                    break;

                case 7:
                    System.out.print("Enter starting index: ");
                    int left = sc.nextInt();

                    System.out.print("Enter ending index: ");
                    int right = sc.nextInt();

                    rangeTotal(left, right);
                    break;

                case 8:
                    System.out.print("Enter target price sum: ");
                    pairSum(sc.nextDouble());
                    break;

                case 9:
                    System.out.print("Enter window size: ");
                    maximumWindow(sc.nextInt());
                    break;

                case 10:
                    System.out.print("Enter text: ");
                    System.out.println(
                        isPalindrome(sc.next())
                        ? "Palindrome"
                        : "Not a palindrome"
                    );
                    break;

                case 11:
                    System.out.print("Enter n (0-30): ");
                    int n = sc.nextInt();

                    if (n >= 0 && n <= 30)
                        System.out.println("Fibonacci: " + fibonacci(n));
                    else
                        System.out.println("Enter a value from 0 to 30.");
                    break;

                case 12:
                    showAnalysis();
                    break;

                case 0:
                    System.out.println("Thank you for using TickerTrail!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}

