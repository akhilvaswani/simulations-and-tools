import java.util.Scanner;
import java.util.Random;

/**
 * Generates a username from first/last name + random number.
 * Format: first letter of last name + first 3 letters of first name + random(1-50)
 */
public class NameApp {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Enter your first name: ");
        String firstName = keyboard.next();

        System.out.println("Enter your last name: ");
        String lastName = keyboard.next();

        // random number between 1 and 50
        Random r = new Random();
        int randomInt = r.nextInt(50) + 1;

        String output = lastName.substring(0, 1) + firstName.substring(0, 3) + randomInt;
        System.out.println(output);
    }
}
