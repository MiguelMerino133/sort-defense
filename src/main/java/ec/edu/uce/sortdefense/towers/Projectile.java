package ec.edu.uce.sortdefense.towers;
import ec.edu.uce.sortdefense.enemies.Enemy;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * A shot that flies toward its target.
 *
 * @author Daniel Riofrio
 */
public class Projectile {
    private static final double SPEED = 420;

    private final Enemy target;
    private final int damage;
    private double x;
    private double y;
    private boolean finished;

    public Projectile(double x, double y, Enemy target, int damage) {
        this.x = x;
        this.y = y;
        this.target = target;
        this.damage = damage;
    }
}
