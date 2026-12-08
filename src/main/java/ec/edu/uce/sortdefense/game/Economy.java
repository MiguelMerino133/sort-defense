package ec.edu.uce.sortdefense.game;

/**
 * Manages player coins for earning rewards and buying towers.
 *
 * @author Camila Narvaez
 */
public class Economy {

    public static final int INITIAL_COINS = 150;

    private int coins;

    public Economy() {
        this(INITIAL_COINS);
    }

    public Economy(int initialCoins) {
        this.coins = Math.max(0, initialCoins);
    }

    public int getCoins() {
        return coins;
    }

    public boolean spend(int amount) {
        if (amount <= 0 || amount > coins) {
            return false;
        }
        coins -= amount;
        return true;
    }

    public void earn(int amount) {
        if (amount > 0) {
            coins += amount;
        }
    }
}