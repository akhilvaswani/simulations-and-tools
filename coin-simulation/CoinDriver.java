import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Creates 20 coins with random values, flips them,
 * and finds the highest value coin that landed on tails.
 */
public class CoinDriver {
    private static final int NUM_COINS = 20;
    private List<Coin> coins = new ArrayList<>();
    private Random random = new Random();

    public CoinDriver() {
        for (int i = 0; i < NUM_COINS; i++) {
            coins.add(new MonetaryCoin(random.nextInt(100), "TAILS"));
        }
    }

    public void flip() {
        for (Coin c : coins) {
            c.flip();
        }
    }

    public static void main(String[] args) {
        CoinDriver driver = new CoinDriver();
        driver.flip();

        // find the highest value tails coin
        int maxVal = 0;
        for (Coin c : driver.coins) {
            MonetaryCoin mc = (MonetaryCoin) c;
            if (mc.getFace() == Coin.TAILS && mc.getValue() > maxVal) {
                maxVal = mc.getValue();
            }
        }
        System.out.println("Highest monetary value of all coins with tails face: $" + maxVal);
    }
}
