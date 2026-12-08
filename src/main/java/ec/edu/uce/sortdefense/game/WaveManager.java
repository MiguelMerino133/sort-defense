package ec.edu.uce.sortdefense.game;

import ec.edu.uce.sortdefense.enemies.Enemy;
import ec.edu.uce.sortdefense.enemies.EnemyManager;
import ec.edu.uce.sortdefense.enemies.EnemyType;
import ec.edu.uce.sortdefense.sorting.SortingAlgorithms;
import ec.edu.uce.sortdefense.sorting.SortStats;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 * Manages the 5 waves of enemies; each wave is generated randomly
 * and sorted by spawn time using Shell Sort.
 *
 * @author Camila Narvaez
 */
public class WaveManager {

    public static final int TOTAL_WAVES = 5;

    private final Random random = new Random();
    private final List<SpawnEntry> waveQueue = new ArrayList<>();

    private int currentWave = 0;
    private double waveElapsedTime = 0.0;
    private int nextSpawnIndex = 0;
    private boolean waveActive = false;

    public static class SpawnEntry {
        private final EnemyType type;
        private final double spawnTime;

        public SpawnEntry(EnemyType type, double spawnTime) {
            this.type = type;
            this.spawnTime = spawnTime;
        }

        public EnemyType getType() {
            return type;
        }

        public double getSpawnTime() {
            return spawnTime;
        }
    }

    public void startNextWave() {
        if (currentWave >= TOTAL_WAVES) {
            waveActive = false;
            return;
        }

        currentWave++;
        waveElapsedTime = 0.0;
        nextSpawnIndex = 0;
        waveActive = true;

        waveQueue.clear();
        int enemyCount = 5 + currentWave * 3;
        double maxSpawnWindow = 6.0 + currentWave * 1.5;

        for (int i = 0; i < enemyCount; i++) {
            double spawnTime = Math.round((random.nextDouble() * maxSpawnWindow) * 100.0) / 100.0;
            EnemyType type = pickEnemyTypeForWave(currentWave);
            waveQueue.add(new SpawnEntry(type, spawnTime));
        }

        sortWaveBySpawnTime();
    }

    public SortStats sortWaveBySpawnTime() {
        Comparator<SpawnEntry> bySpawnTime = Comparator.comparingDouble(SpawnEntry::getSpawnTime);
        return SortingAlgorithms.shellSort(waveQueue, bySpawnTime);
    }

    public void update(double dt, EnemyManager enemies) {
        if (!waveActive || enemies == null) {
            return;
        }

        waveElapsedTime += dt;

        while (nextSpawnIndex < waveQueue.size()) {
            SpawnEntry entry = waveQueue.get(nextSpawnIndex);
            if (entry.getSpawnTime() <= waveElapsedTime) {
                enemies.add(new Enemy(entry.getType()));
                nextSpawnIndex++;
            } else {
                break;
            }
        }

        if (nextSpawnIndex >= waveQueue.size() && enemies.getEnemies().isEmpty()) {
            waveActive = false;
        }
    }

    public boolean isFinished() {
        return currentWave >= TOTAL_WAVES && !waveActive;
    }

    public int getCurrentWave() {
        return currentWave;
    }

    public boolean isWaveActive() {
        return waveActive;
    }

    private EnemyType pickEnemyTypeForWave(int wave) {
        int roll = random.nextInt(100);
        if (wave == 1) {
            return EnemyType.NORMAL;
        }
        if (wave == 2) {
            return roll < 70 ? EnemyType.NORMAL : EnemyType.FAST;
        }
        if (roll < 45) {
            return EnemyType.NORMAL;
        } else if (roll < 75) {
            return EnemyType.FAST;
        } else {
            return EnemyType.TANK;
        }
    }
}