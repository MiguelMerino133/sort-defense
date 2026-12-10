package ec.edu.uce.sortdefense.game;

import ec.edu.uce.sortdefense.enemies.Enemy;
import ec.edu.uce.sortdefense.enemies.EnemyManager;
import ec.edu.uce.sortdefense.enemies.EnemyType;
import ec.edu.uce.sortdefense.sorting.DebugOverlay;
import ec.edu.uce.sortdefense.sorting.SortStats;
import ec.edu.uce.sortdefense.sorting.SortingAlgorithms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 * Manages the 5 waves of enemies; each wave is generated randomly
 * and sorted by spawn time using Shell Sort.
 *
 * Why Shell Sort: each wave creates many enemies with random spawn times.
 * That big random list must be sorted only once, at the start of the wave.
 * In our benchmark, Shell was the fastest algorithm for big random lists.
 *
 * @author Camila Narvaez
 */
public class WaveManager {

    public static final int TOTAL_WAVES = 5;
    private static final double PAUSE_BETWEEN_WAVES = 6.0;
    private static final double FIRST_WAVE_DELAY = 3.0;

    private final Random random = new Random();
    private final List<SpawnEntry> waveQueue = new ArrayList<>();
    private final DebugOverlay debug;

    private int currentWave = 0;
    private double waveElapsedTime = 0.0;
    private int nextSpawnIndex = 0;
    private boolean waveActive = false;
    private double pauseTimer = FIRST_WAVE_DELAY;

    public WaveManager(DebugOverlay debug) {
        this.debug = debug;
    }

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
        int enemyCount = 10 + currentWave * 6;
        double maxSpawnWindow = 12.0 + currentWave * 3.0;

        for (int i = 0; i < enemyCount; i++) {
            double spawnTime = Math.round((random.nextDouble() * maxSpawnWindow) * 100.0) / 100.0;
            EnemyType type = pickEnemyTypeForWave(currentWave);
            waveQueue.add(new SpawnEntry(type, spawnTime));
        }

        SortStats stats = sortWaveBySpawnTime();
        debug.record("Wave generation", "Shell", stats);
    }

    public SortStats sortWaveBySpawnTime() {
        Comparator<SpawnEntry> bySpawnTime = Comparator.comparingDouble(SpawnEntry::getSpawnTime);
        return SortingAlgorithms.shellSort(waveQueue, bySpawnTime);
    }

    /** Releases the enemies whose spawn time has arrived, and starts the next wave after a pause. */
    public void update(double dt, EnemyManager enemies) {
        if (enemies == null) {
            return;
        }
        if (!waveActive) {
            if (currentWave < TOTAL_WAVES) {
                pauseTimer -= dt;
                if (pauseTimer <= 0) {
                    startNextWave();
                }
            }
            return;
        }

        waveElapsedTime += dt;

        while (nextSpawnIndex < waveQueue.size()) {
            SpawnEntry entry = waveQueue.get(nextSpawnIndex);
            if (entry.getSpawnTime() <= waveElapsedTime) {
                Enemy enemy = new Enemy(entry.getType(), entry.getSpawnTime());
                enemy.scaleHealth(1.0 + (currentWave - 1) * 0.55);
                enemies.add(enemy);
                nextSpawnIndex++;
            } else {
                break;
            }
        }

        if (nextSpawnIndex >= waveQueue.size() && enemies.getEnemies().isEmpty()) {
            waveActive = false;
            pauseTimer = PAUSE_BETWEEN_WAVES;
        }
    }

    public boolean isFinished() {
        return currentWave >= TOTAL_WAVES && !waveActive;
    }

    public int getWave() {
        return currentWave;
    }

    public boolean isWaveRunning() {
        return waveActive;
    }

    public double getPauseTimer() {
        return Math.max(0, pauseTimer);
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