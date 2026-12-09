package ec.edu.uce.sortdefense.enemies;

import java.awt.Color;

/**
 * The three kinds of enemy. FAST enemies overtake slower ones (Bubble Sort step).
 *
 * @author Erick Oña
 */
public enum EnemyType {
    NORMAL(55, 40, 6, 14, new Color(220, 80, 40)),
    FAST(105, 24, 7, 11, new Color(60, 220, 240)),
    TANK(32, 140, 15, 18, new Color(150, 50, 160));

    private final double speed;
    private final int maxHealth;
    private final int reward;
    private final int radius;
    private final Color color;

    EnemyType(double speed, int maxHealth, int reward, int radius, Color color) {
        this.speed = speed;
        this.maxHealth = maxHealth;
        this.reward = reward;
        this.radius = radius;
        this.color = color;
    }

    public double getSpeed() { return speed; }
    public int getMaxHealth() { return maxHealth; }
    public int getReward() { return reward; }
    public int getRadius() { return radius; }
    public Color getColor() { return color; }
}