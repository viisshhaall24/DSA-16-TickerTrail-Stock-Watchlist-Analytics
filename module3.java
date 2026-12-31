
import java.util.*;

class Module3 {

    static String[] stocks = {
        "AAPL", "TSLA", "MSFT", "GOOG", "AMZN"
    };

    static double[] prices = {
        200, 300, 400, 250, 350
    };

    static int[] quantity = {
        5, 2, 3, 4, 2
    };

    static int count = 5;

    // Display stock array
    static void display() {

        System.out.println("Ticker\tPrice\tQuantity");

        for (int i = 0; i < count; i++) {

            System.out.println(
                stocks[i] + "\t" +
                prices[i] + "\t" +
                quantity[i]
            );
        }
    }

    // Two pointers
    static void pairSum(double target) {

        int[] sorted = new int[count];

        for (int i = 0; i < count; i++)
            sorted[i] = i;

        // Sort indices according to prices
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {

                if (prices[sorted[i]] > prices[sorted[j]]) {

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
                prices[sorted[left]] + prices[sorted[right]];

            if (sum == target) {

                System.out.println(
                    stocks[sorted[left]] + " + " +
                    stocks[sorted[right]]
                );

                return;

            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Pair not found!");
    }

    // Sliding window
    static void slidingWindow(int k) {

        if (k <= 0 || k > count) {
            System.out.println("Invalid window size!");
            return;
        }

        double sum = 0;

        for (int i = 0; i < k; i++)
            sum += prices[i] * quantity[i];

        double max = sum;

        for (int i = k; i < count; i++) {

            sum += prices[i] * quantity[i];
            sum -= prices[i-k] * quantity[i-k];

            max = Math.max(max, sum);
        }

        System.out.println("Maximum window value: " + max);
    }

    // Prefix sum
    static void prefixSum() {

        double[] prefix = new double[count + 1];

        for (int i = 0; i < count; i++) {

            prefix[i + 1] =
                prefix[i] + prices[i] * quantity[i];
        }

        System.out.println("Portfolio range total: " +
            (prefix[count] - prefix[0]));
    }

    // HashMap counting
    static void stockFrequency() {

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < count; i++) {

            map.put(
                stocks[i],
                map.getOrDefault(stocks[i], 0) + 1
            );
        }

        System.out.println("Stock frequency: " + map);
    }

    // Linear search
    static void search(String name) {

        for (int i = 0; i < count; i++) {

            if (stocks[i].equalsIgnoreCase(name)) {

                System.out.println("Stock found!");
                System.out.println("Price: " + prices[i]);

                return;
            }
        }

        System.out.println("Stock not found!");
    }

    // String palindrome
    static boolean palindrome(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right))
                return false;

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== TICKERTRAIL =====");
            System.out.println("1. Display Stocks");
            System.out.println("2. Two Pointer Pair Sum");
            System.out.println("3. Sliding Window");
            System.out.println("4. Prefix Sum");
            System.out.println("5. Stock Frequency");
            System.out.println("6. Search Stock");
            System.out.println("7. Palindrome Check");
            System.out.println("0. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    display();
                    break;

                case 2:
                    System.out.print("Enter target price sum: ");
                    pairSum(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter window size: ");
                    slidingWindow(sc.nextInt());
                    break;

                case 4:
                    prefixSum();
                    break;

                case 5:
                    stockFrequency();
                    break;

                case 6:
                    System.out.print("Enter ticker: ");
                    search(sc.next());
                    break;

                case 7:
                    System.out.print("Enter text: ");

                    System.out.println(
                        palindrome(sc.next())
                        ? "Palindrome"
                        : "Not Palindrome"
                    );
                    break;
            }

        } while (choice != 0);

        sc.close();
    }
}
