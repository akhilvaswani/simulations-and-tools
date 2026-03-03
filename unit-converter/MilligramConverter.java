import java.util.Scanner;

/**
 * Takes kilograms, grams, and milligrams — converts everything to total milligrams.
 */
public class MilligramConverter {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter kilograms:");
        int kilograms = scan.nextInt();
        System.out.println("Enter grams:");
        int grams = scan.nextInt();
        System.out.println("Enter milligrams:");
        int milligrams = scan.nextInt();

        int millik = kilograms * 1000000;
        int millig = grams * 1000;
        System.out.println((millik + millig + milligrams) + " milligrams");
    }
}
