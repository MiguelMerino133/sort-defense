package ec.edu.uce.sortdefense.towers;
import java.awt.Color;
/**
 * The kinds of tower.
 *
 * @author Daniel Riofrio
 */
public enum TowerType {
    ARCHER("Archer", 50, 115, 9, 0.5, new Color(70, 110, 180)),
    CANNON("Cannon", 120, 135, 32, 1.4, new Color(90, 90, 90)),
    SNIPER("Sniper", 90, 230, 22, 1.2, new Color(60, 140, 90));

    private final String label;
    private final int cost;
    private final double range;
    private final int damage;
    private final double reloadSeconds;
    private final Color color;

    TowerType(String label, int cost, double range, int damage, double reloadSeconds, Color color) {
        this.label = label;
        this.cost = cost;
        this.range = range;
        this.damage = damage;
        this.reloadSeconds = reloadSeconds;
        this.color = color;
    }

    public String getLabel() { return label; }
    public int getCost() { return cost; }
    public double getRange() { return range; }
    public int getDamage() { return damage; }
    public double getReloadSeconds() { return reloadSeconds; }
    public Color getColor() { return color; }
}
