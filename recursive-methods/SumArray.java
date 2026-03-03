import java.util.Scanner;

/**
 * Recursively sums elements of an array.
 * Base case: n == 0 returns 0
 * Recursive: arr[n-1] + sumArray(arr, n-1)
 */
public class SumArray {

    public static int sumArray(int arr[], int n) {
        if (n == 0) {
            return 0;
        }
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();

        System.out.println("Enter the elements of the array:");
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter how many elements to sum: ");
        int numberToAdd = sc.nextInt();
        System.out.println("Sum: " + sumArray(arr, numberToAdd));
    }
}
