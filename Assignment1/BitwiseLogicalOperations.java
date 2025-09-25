import java.util.Scanner;

public class BitwiseLogicalOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two integers
        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter value of b: ");
        int b = sc.nextInt();

        // Sum of a and b
        System.out.println("Sum of a and b: " + (a + b));

        // Bitwise AND of a and b
        System.out.println("Bitwise AND (a & b): " + (a & b));

        // Bitwise OR of a and b
        System.out.println("Bitwise OR (a | b): " + (a | b));

        // Bitwise XOR of a and b
        System.out.println("Bitwise XOR (a ^ b): " + (a ^ b));

        // Left shift a by 2 bits
        System.out.println("Left shift a by 2 bits (a << 2): " + (a << 2));

        // Right shift b by 3 bits
        System.out.println("Right shift b by 3 bits (b >> 3): " + (b >> 3));

        // Logical AND between conditions (a > 10) and (b < 20)
        System.out.println("Logical AND ((a > 10) && (b < 20)): " + ((a > 10) && (b < 20)));

        // Logical OR between conditions (a % 2 == 0) and (b % 2 != 0)
        System.out.println("Logical OR ((a % 2 == 0) || (b % 2 != 0)): " + ((a % 2 == 0) || (b % 2 != 0)));

        sc.close();
    }
}
