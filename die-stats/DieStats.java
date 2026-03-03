import java.util.Arrays;

/**
 * Takes a 2D array of dice rolls and counts
 * how many even values appear in each row.
 *
 * Example: {{2,4,6},{3,3,5}} -> [3, 0]
 */
public class DieStats {

    public static int[] dieStats(int arr[][]) {
        int ans[] = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int temp = 0;
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] % 2 == 0) {
                    temp++;
                }
            }
            ans[i] = temp;
        }
        return ans;
    }

    public static void main(String[] args) {
        int dice[][] = {{2, 4, 6}, {3, 3, 5}};
        int ans[] = dieStats(dice);
        System.out.println("Even counts per row: " + Arrays.toString(ans));
    }
}
