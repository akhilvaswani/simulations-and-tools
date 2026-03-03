/**
 * A coin with a monetary value. Extends Coin with flip/value functionality.
 */
public class MonetaryCoin extends Coin {
    private int value;

    public MonetaryCoin(int value, String face) {
        this.value = value;
        flip();
    }

    public void flip() {
        face = (int) (Math.random() * 2);
    }

    public String toString() {
        String faceName;
        if (face == HEADS)
            faceName = "Heads";
        else
            faceName = "Tails";
        return faceName + " $" + value;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
