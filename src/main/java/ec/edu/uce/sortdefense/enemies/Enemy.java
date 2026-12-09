package ec.edu.uce.sortdefense.enemies;

import ec.edu.uce.sortdefense.map.Path;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Point2D;

/**
 * One enemy. Its "progress" is how many pixels it has walked along the path.
 * The bigger the progress, the closer it is to the castle.
 *
 * @author Erick Oña
 */
public class Enemy {

    private final EnemyType type;
    private final double spawnTime;
    private int health;
    private double progress;
    private double x;
    private double y;
    private boolean reachedEnd;
    private double extraHealthFactor = 1.0;

    public Enemy(EnemyType type, double spawnTime) {
        this.type = type;
        this.spawnTime = spawnTime;
        this.health = type.getMaxHealth();
    }

    /** Later waves make enemies stronger. */
    public void scaleHealth(double factor) {
        extraHealthFactor = factor;
        health = (int) Math.round(type.getMaxHealth() * factor);
    }

    public void update(double dt, Path path) {
        progress += type.getSpeed() * dt;
        Point2D.Double p = path.positionAt(progress);
        x = p.x;
        y = p.y;
        if (progress >= path.getTotalLength()) {
            reachedEnd = true;
        }
    }

    public void takeDamage(int damage) {
        health -= damage;
    }

    public boolean isAlive() { return health > 0; }
    public boolean hasReachedEnd() { return reachedEnd; }
    public double getProgress() { return progress; }
    public double getSpawnTime() { return spawnTime; }
    public double getX() { return x; }
    public double getY() { return y; }
    public int getReward() { return type.getReward(); }
    public EnemyType getType() { return type; }

    public void draw(Graphics2D g) {
        int r = type.getRadius();
        g.setColor(type.getColor());
        g.fillOval((int) x - r, (int) y - r, r * 2, r * 2);
        g.setColor(new Color(30, 30, 30));
        g.drawOval((int) x - r, (int) y - r, r * 2, r * 2);
        double maxHealth = type.getMaxHealth() * extraHealthFactor;
        double ratio = Math.max(0, health / maxHealth);
        g.setColor(Color.RED);
        g.fillRect((int) x - r, (int) y - r - 7, r * 2, 4);
        g.setColor(Color.GREEN);
        g.fillRect((int) x - r, (int) y - r - 7, (int) (r * 2 * ratio), 4);
    }
}
