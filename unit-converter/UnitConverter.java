import java.util.Scanner;

/**
 * Converts inches to feet and remaining inches.
 */
public class UnitConverter {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter inches:");
        int inches = scan.nextInt();
        System.out.println(inches / 12 + " feet and " + inches % 12 + " inches.");
    }
}
