import java.util.Scanner;

/**
 * Recommends an activity based on the temperature.
 * 80+: swimming, 60-79: tennis, 40-59: golf, below 40: skiing
 * If extreme (>95 or <20), also suggests visiting shops.
 */
public class LakeLazyDays {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter temperature: ");
        double temp = in.nextDouble();

        if (temp >= 80) {
            System.out.println("swimming");
        } else if (temp >= 60) {
            System.out.println("tennis");
        } else if (temp >= 40) {
            System.out.println("golf");
        } else {
            System.out.println("skiing");
        }

        if (temp > 95 || temp < 20) {
            System.out.println("Visit our shops!");
        }
    }
}
