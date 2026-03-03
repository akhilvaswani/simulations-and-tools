import java.util.Scanner;
import java.text.NumberFormat;

/**
 * Computes an employee's raise based on their performance rating.
 * Rating can be "Excellent", "Good", or "Poor".
 */
public class Salary {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the current salary: ");
        double currentSalary = scan.nextDouble();

        System.out.print("Enter the performance rating (Excellent, Good, or Poor): ");
        String rating = scan.next();

        double raise;
        if (rating.equals("Excellent")) {
            raise = currentSalary * 0.06;
        } else if (rating.equals("Good")) {
            raise = currentSalary * 0.04;
        } else {
            raise = currentSalary * 0.015;
        }

        double newSalary = currentSalary + raise;

        NumberFormat money = NumberFormat.getCurrencyInstance();
        System.out.println();
        System.out.println("Current Salary: " + money.format(currentSalary));
        System.out.println("Amount of your raise: " + money.format(raise));
        System.out.println("Your new salary: " + money.format(newSalary));
    }
}
