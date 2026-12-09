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

    public void update(double dt) {
        if (!target.isAlive() || target.hasReachedEnd()) {
            finished = true;
            return;
        }
        double dx = target.getX() - x;
        double dy = target.getY() - y;
        double distance = Math.hypot(dx, dy);
        double step = SPEED * dt;
        if (distance <= step) {
            target.takeDamage(damage);
            finished = true;
        } else {
            x += dx / distance * step;
            y += dy / distance * step;
        }
    }

    public boolean isFinished() {
        return finished;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(255, 240, 120));
        g.fillOval((int) x - 4, (int) y - 4, 8, 8);
    }
}
