package ec.edu.uce.sortdefense.towers;

import ec.edu.uce.sortdefense.enemies.Enemy;
import ec.edu.uce.sortdefense.map.GameMap;
import ec.edu.uce.sortdefense.sorting.SortStats;
import ec.edu.uce.sortdefense.sorting.SortingAlgorithms;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * One tower; finds the nearest enemy with one Selection Sort pass.
 *
 * @author Daniel Riofrio
 */
public class Tower {
    private final TowerType type;
    private final int col;
    private final int row;
    private final double x;
    private final double y;
    private double cooldown;

    public Tower(TowerType type, int col, int row) {
        this.type = type;
        this.col = col;
        this.row = row;
        this.x = col * GameMap.TILE + GameMap.TILE / 2.0;
        this.y = GameMap.OFFSET_Y + row * GameMap.TILE + GameMap.TILE / 2.0;
    }

    /** Returns a new projectile when it shoots, or null when it does not. */
    public Projectile update(double dt, List<Enemy> enemies, SortStats stats) {
        cooldown -= dt;
        if (cooldown > 0) {
            return null;
        }
        List<Enemy> inRange = new ArrayList<>();
        for (Enemy e : enemies) {
            if (distanceTo(e) <= type.getRange()) {
                inRange.add(e);
            }
        }
        int index = SortingAlgorithms.selectMinIndex(inRange, Comparator.comparingDouble(this::distanceTo), stats);
        if (index < 0) {
            return null;
        }
        cooldown = type.getReloadSeconds();
        return new Projectile(x, y, inRange.get(index), type.getDamage());
    }

    private double distanceTo(Enemy e) {
        return Math.hypot(e.getX() - x, e.getY() - y);
    }

    public int getCol() { return col; }
    public int getRow() { return row; }

    public void draw(Graphics2D g, boolean showRange) {
        int size = GameMap.TILE - 8;
        int left = (int) x - size / 2;
        int top = (int) y - size / 2;
        g.setColor(type.getColor());
        g.fillRect(left, top, size, size);
        g.setColor(Color.BLACK);
        g.drawRect(left, top, size, size);
        g.setColor(new Color(220, 225, 240));
        g.fillOval((int) x - 7, (int) y - 7, 14, 14);
        if (showRange) {
            int r = (int) type.getRange();
            g.setColor(new Color(255, 255, 255, 90));
            g.drawOval((int) x - r, (int) y - r, r * 2, r * 2);
        }
    }
}
