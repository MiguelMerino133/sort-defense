package ec.edu.uce.sortdefense.towers;
import ec.edu.uce.sortdefense.enemies.Enemy;
import ec.edu.uce.sortdefense.map.GameMap;
import ec.edu.uce.sortdefense.sorting.DebugOverlay;
import ec.edu.uce.sortdefense.sorting.SortStats;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Places towers and moves their projectiles.
 *
 * @author Daniel Riofrio
 */
public class TowerManager {

    private final List<Tower> towers = new ArrayList<>();
    private final List<Projectile> projectiles = new ArrayList<>();
    private final GameMap map;
    private final DebugOverlay debug;

    public TowerManager(GameMap map, DebugOverlay debug) {
        this.map = map;
        this.debug = debug;
    }

    /** Places a tower if the tile is free grass. Paying is checked before calling this. */
    public boolean placeTower(int col, int row, TowerType type) {
        if (!map.isBuildable(col, row)) {
            return false;
        }
        towers.add(new Tower(type, col, row));
        map.setOccupied(col, row);
        return true;
    }

    public boolean canPlace(int col, int row) {
        return map.isBuildable(col, row);
    }

    public void update(double dt, List<Enemy> enemies) {
        SortStats stats = new SortStats();
        for (Tower t : towers) {
            Projectile p = t.update(dt, enemies, stats);
            if (p != null) {
                projectiles.add(p);
            }
        }
        debug.record("Tower targeting", "Selection", stats);

        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            Projectile p = it.next();
            p.update(dt);
            if (p.isFinished()) {
                it.remove();
            }
        }
    }

    public int getTowerCount() {
        return towers.size();
    }

    public void draw(Graphics2D g, boolean showRanges) {
        for (Tower t : towers) {
            t.draw(g, showRanges);
        }
        for (Projectile p : projectiles) {
            p.draw(g);
        }
    }
}
