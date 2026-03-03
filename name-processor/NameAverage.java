import java.util.Scanner;

/**
 * Takes 4 names, calculates the average length and extracts initials.
 */
public class NameAverage {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        String name1, name2, name3, name4;

        System.out.println("Enter your first name: ");
        name1 = keyboard.next();

        System.out.println("Enter your second name: ");
        name2 = keyboard.next();

        System.out.println("Enter your third name: ");
        name3 = keyboard.next();

        System.out.println("Enter your fourth name: ");
        name4 = keyboard.next();

        double average = (name1.length() + name2.length() + name3.length() + name4.length()) / 4.0;
        String initials = name1.charAt(0) + "" + name2.charAt(0) + "" + name3.charAt(0) + "" + name4.charAt(0);

        System.out.println("average  " + average);
        System.out.println("initials  " + initials);
    }
}
