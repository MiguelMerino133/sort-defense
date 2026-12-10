package ec.edu.uce.sortdefense.enemies;

import ec.edu.uce.sortdefense.map.Path;
import ec.edu.uce.sortdefense.sorting.DebugOverlay;
import ec.edu.uce.sortdefense.sorting.SortStats;
import ec.edu.uce.sortdefense.sorting.SortingAlgorithms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * Moves all enemies and keeps them in "lane order": the first in the list is the one
 * closest to the castle.
 *
 * Why Bubble Sort: enemies walk in a line. When a fast enemy catches the one in front,
 * it overtakes it, which is a swap between neighbors. One Bubble pass per update fixes
 * every overtake, because between two updates an enemy can only pass its direct neighbor.
 *
 * @author Erick Oña
 */
public class EnemyManager {

    /** Lane order: bigger progress first (closest to the castle). */
    private static final Comparator<Enemy> LANE_ORDER =
            Comparator.comparingDouble(Enemy::getProgress).reversed();

    private final List<Enemy> enemies = new ArrayList<>();
    private final Path path;
    private final DebugOverlay debug;

    private int reachedCastle;
    private int rewardsEarned;
    private int overtakes;

    public EnemyManager(Path path, DebugOverlay debug) {
        this.path = path;
        this.debug = debug;
    }

    /** A new enemy starts at the beginning of the path, so it goes to the end of the lane. */
    public void add(Enemy enemy) {
        enemy.update(0, path);
        enemies.add(enemy);
    }

    public void update(double dt) {
        for (Enemy e : enemies) {
            e.update(dt, path);
        }
        SortStats stats = SortingAlgorithms.bubblePass(enemies, LANE_ORDER);
        overtakes += (int) (stats.getMovements() / 3);
        debug.record("Overtaking", "Bubble", stats);

        Iterator<Enemy> it = enemies.iterator();
        while (it.hasNext()) {
            Enemy e = it.next();
            if (!e.isAlive()) {
                rewardsEarned += e.getReward();
                it.remove();
            } else if (e.hasReachedEnd()) {
                reachedCastle++;
                it.remove();
            }
        }
    }

    /** Enemies in lane order (index 0 = closest to the castle). */
    public List<Enemy> getEnemies() {
        return enemies;
    }

    /** Returns and clears the number of enemies that reached the castle since the last call. */
    public int collectReachedCastle() {
        int value = reachedCastle;
        reachedCastle = 0;
        return value;
    }

    /** Returns and clears the coins earned from defeated enemies since the last call. */
    public int collectRewards() {
        int value = rewardsEarned;
        rewardsEarned = 0;
        return value;
    }

    public int getOvertakes() {
        return overtakes;
    }

    public boolean isEmpty() {
        return enemies.isEmpty();
    }
}

