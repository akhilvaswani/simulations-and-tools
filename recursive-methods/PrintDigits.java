import java.util.Scanner;

/**
 * Recursively prints each digit of an integer (reversed).
 * Uses n % 10 to get last digit, n / 10 to shrink.
 */
public class PrintDigits {

    public static void printDigits(int n) {
        if (n > 0) {
            System.out.print(n % 10);
            printDigits(n / 10);
        } else {
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = in.nextInt();
        printDigits(n);
    }
}
