
import java.util.*;

class Module2 {

    static String[] stocks = {
        "AAPL", "TSLA", "MSFT"
    };

    static double[] prices = {
        200, 300, 400
    };

    static int[] quantity = {
        5, 2, 3
    };

    static int count = 3;

    // Recursive portfolio total
    static double portfolioTotal(int index) {

        if (index == count)
            return 0;

        return prices[index] * quantity[index]
                + portfolioTotal(index + 1);
    }

    // Recursive stock counting
    static int countStocks(int index) {

        if (index == count)
            return 0;

        return 1 + countStocks(index + 1);
    }

    // Recursive highest price
    static double highestPrice(int index, double max) {

        if (index == count)
            return max;

        return highestPrice(
            index + 1,
            Math.max(max, prices[index])
        );
    }

    // Factorial
    static int factorial(int n) {

        if (n <= 1)
            return 1;

        return n * factorial(n - 1);
    }

    // Fibonacci
    static int fibonacci(int n) {

        if (n <= 1)
            return n;

        return fibonacci(n - 1)
                + fibonacci(n - 2);
    }

    // Recursive string reversal
    static String reverse(String str) {

        if (str.isEmpty())
            return str;

        return reverse(str.substring(1))
                + str.charAt(0);
    }

    // Recursive palindrome
    static boolean palindrome(
        String str, int left, int right) {

        if (left >= right)
            return true;

        if (str.charAt(left) != str.charAt(right))
            return false;

        return palindrome(str, left + 1, right - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== TICKERTRAIL =====");

        System.out.println(
            "Portfolio Value: " + portfolioTotal(0)
        );

        System.out.println(
            "Total Stocks: " + countStocks(0)
        );

        System.out.println(
            "Highest Price: " + highestPrice(0, 0)
        );

        System.out.print("Enter number for factorial: ");
        int n = sc.nextInt();

        if (n >= 0 && n <= 12)
            System.out.println("Factorial: " + factorial(n));
        else
            System.out.println("Enter a number between 0 and 12.");

        System.out.print("Enter Fibonacci position: ");
        n = sc.nextInt();

        if (n >= 0 && n <= 30)
            System.out.println("Fibonacci: " + fibonacci(n));
        else
            System.out.println("Enter a number between 0 and 30.");

        System.out.print("Enter text: ");
        String str = sc.next();

        System.out.println("Reverse: " + reverse(str));

        System.out.println(
            palindrome(str, 0, str.length() - 1)
            ? "Palindrome"
            : "Not Palindrome"
        );

        sc.close();
    }
}
