import java.util.Scanner;

public class MathematicalOperations {
    public static void checkSign(int n) {
        if (n > 0)
            System.out.println(n + " is Positive.");
        else if (n < 0)
            System.out.println(n + " is Negative.");
        else
            System.out.println("The number is Zero.");
    }

    // Function to check Even/Odd
    public static void checkEvenOdd(int n) {
        if (n % 2 == 0)
            System.out.println(n + " is Even.");
        else
            System.out.println(n + " is Odd.");
    }

    // Function to check Prime/Non-Prime
    public static void checkPrime(int n) {
        if (n <= 1) {
            System.out.println(n + " is Non-Prime.");
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime)
            System.out.println(n + " is Prime.");
        else
            System.out.println(n + " is Non-Prime.");
    }

    // Function to calculate Sum of digits
    public static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // Function to reverse number
    public static int reverseNumber(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check Positive / Negative / Zero
        checkSign(num);

        // Check Even / Odd
        checkEvenOdd(num);

        // Check Prime / Non-Prime
        checkPrime(num);

        // Operations on 3-digit number
        if (num >= 100 && num <= 999) {
            System.out.println("Sum of digits of " + num + " = " + sumOfDigits(num));
            System.out.println("Reverse of " + num + " = " + reverseNumber(num));
        } else {
            System.out.println("Number is not 3-digit.");
        }

        sc.close();
    }
}
