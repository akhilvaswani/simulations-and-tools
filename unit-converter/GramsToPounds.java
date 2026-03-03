import java.util.Scanner;

/**
 * Converts grams to pounds (1 pound = 453.592 grams).
 */
public class GramsToPounds {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter grams:");
        double grams = scan.nextFloat();
        double pounds = grams / 453.592;
        System.out.println(pounds + " pounds");
    }
}
