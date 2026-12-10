package ec.edu.uce.sortdefense.core;

import ec.edu.uce.sortdefense.enemies.Enemy;
import ec.edu.uce.sortdefense.enemies.EnemyManager;
import ec.edu.uce.sortdefense.game.Economy;
import ec.edu.uce.sortdefense.game.GameOverScreen;
import ec.edu.uce.sortdefense.game.HighScores;
import ec.edu.uce.sortdefense.game.Hud;
import ec.edu.uce.sortdefense.game.MenuScreen;
import ec.edu.uce.sortdefense.game.Shop;
import ec.edu.uce.sortdefense.game.WaveManager;
import ec.edu.uce.sortdefense.map.GameMap;
import ec.edu.uce.sortdefense.sorting.Algorithm;
import ec.edu.uce.sortdefense.sorting.DebugOverlay;
import ec.edu.uce.sortdefense.sorting.SortStats;
import ec.edu.uce.sortdefense.sorting.SortingAlgorithms;
import ec.edu.uce.sortdefense.towers.TowerManager;
import ec.edu.uce.sortdefense.towers.TowerType;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/**
 * The heart of the game: it owns every system, calls update() and draw() on each one,
 * and handles the mouse and keyboard. Like an orchestra conductor, it plays no instrument:
 * it only tells every system when to play.
 *
 * Why Insertion Sort for the render order: enemies are drawn from top to bottom (by Y) so
 * the lower ones cover the upper ones. Between two frames they barely move, so the list is
 * almost sorted, which is the best case of Insertion Sort.
 *
 * @author Miguel Merino
 */
public class GamePanel extends JPanel {

    public static final int WIDTH = 960;
    public static final int HEIGHT = 680;
    private static final int STARTING_LIVES = 20;
    private static final int STARTING_COINS = 150;

    private enum State { MENU, PLAYING, GAME_OVER }

    private final DebugOverlay debug = new DebugOverlay();
    private final MenuScreen menu = new MenuScreen();
    private final GameOverScreen gameOverScreen = new GameOverScreen();
    private final Hud hud = new Hud();
    private final HighScores highScores = new HighScores(debug);

    private State state = State.MENU;
    private GameMap map;
    private EnemyManager enemies;
    private TowerManager towers;
    private WaveManager waves;
    private Economy economy;
    private Shop shop;
    private int lives;
    private int score;
    private boolean victory;
    private boolean showRanges;
    private int hoverCol = -1;
    private int hoverRow = -1;

    /** Enemies in drawing order (top to bottom). Kept between frames so it stays almost sorted. */
    private final List<Enemy> renderList = new ArrayList<>();
    private final Set<Enemy> renderSet = Collections.newSetFromMap(new IdentityHashMap<>());
    private Algorithm renderAlgorithm = Algorithm.INSERTION;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setFocusable(true);
        setBackground(Color.BLACK);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKey(e.getKeyCode());
            }
        });
        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                hoverCol = e.getX() / GameMap.TILE;
                hoverRow = (e.getY() - GameMap.OFFSET_Y) / GameMap.TILE;
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    /** Creates a fresh game (used when pressing ENTER in the menu or after game over). */
    public void startGame() {
        map = new GameMap();
        enemies = new EnemyManager(map.getPath(), debug);
        towers = new TowerManager(map, debug);
        waves = new WaveManager(debug);
        economy = new Economy(STARTING_COINS);
        shop = new Shop(debug);
        lives = STARTING_LIVES;
        score = 0;
        renderList.clear();
        renderSet.clear();
        state = State.PLAYING;
    }

    /** One step of the game. dt = seconds since the last step. */
    public void tick(double dt) {
        if (state != State.PLAYING) {
            return;
        }
        waves.update(dt, enemies);
        enemies.update(dt);
        int earned = enemies.collectRewards();
        economy.earn(earned);
        score += earned;
        lives -= enemies.collectReachedCastle();
        towers.update(dt, enemies.getEnemies());
        updateRenderOrder();

        if (lives <= 0) {
            lives = 0;
            endGame(false);
        } else if (waves.isFinished() && enemies.isEmpty()) {
            score += lives * 10;
            endGame(true);
        }
    }

    /** Keeps the render list in sync with the alive enemies and sorts it by Y. */
    private void updateRenderOrder() {
        renderList.removeIf(e -> !e.isAlive() || e.hasReachedEnd());
        renderSet.retainAll(renderList);
        for (Enemy e : enemies.getEnemies()) {
            if (renderSet.add(e)) {
                renderList.add(e);
            }
        }
        SortStats stats = SortingAlgorithms.sort(renderAlgorithm, renderList, Comparator.comparingDouble(Enemy::getY));
        debug.record("Render order", renderAlgorithm.getLabel(), stats);
    }

    private void endGame(boolean won) {
        victory = won;
        highScores.addScore(score);
        state = State.GAME_OVER;
    }

    private void handleKey(int key) {
        switch (key) {
            case KeyEvent.VK_ENTER -> {
                if (state != State.PLAYING) {
                    startGame();
                }
            }
            case KeyEvent.VK_F3 -> debug.toggle();
            case KeyEvent.VK_R -> {
                if (state == State.GAME_OVER) {
                    startGame();
                } else {
                    showRanges = !showRanges;
                }
            }
            case KeyEvent.VK_1 -> renderAlgorithm = Algorithm.BUBBLE;
            case KeyEvent.VK_2 -> renderAlgorithm = Algorithm.SELECTION;
            case KeyEvent.VK_3 -> renderAlgorithm = Algorithm.INSERTION;
            case KeyEvent.VK_4 -> renderAlgorithm = Algorithm.SHELL;
            default -> { }
        }
    }

    private void handleClick(int x, int y) {
        requestFocusInWindow();
        if (state != State.PLAYING || shop.handleClick(x, y)) {
            return;
        }
        int col = x / GameMap.TILE;
        int row = (y - GameMap.OFFSET_Y) / GameMap.TILE;
        tryBuild(col, row);
    }

    /** Builds the selected tower if the tile is free and the player can pay for it. */
    public boolean tryBuild(int col, int row) {
        TowerType type = shop.getSelectedTower();
        if (towers.canPlace(col, row) && economy.spend(type.getCost())) {
            return towers.placeTower(col, row, type);
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        render(g);
    }

    /** Draws the whole frame. Public so it can also be drawn into an image (screenshots). */
    public void render(Graphics2D g) {
        if (state == State.MENU) {
            menu.draw(g, WIDTH, HEIGHT);
            return;
        }
        map.draw(g);
        if (map.isBuildable(hoverCol, hoverRow)) {
            g.setColor(new Color(255, 255, 255, 70));
            g.fillRect(hoverCol * GameMap.TILE, GameMap.OFFSET_Y + hoverRow * GameMap.TILE, GameMap.TILE, GameMap.TILE);
        }
        towers.draw(g, showRanges);
        for (Enemy e : renderList) {
            e.draw(g);
        }
        hud.draw(g, WIDTH, waves.getWave(), WaveManager.TOTAL_WAVES, lives, economy.getCoins());
        drawExtraInfo(g);
        shop.draw(g, economy.getCoins());
        debug.draw(g, 10, 50, renderAlgorithm.getLabel());
        if (state == State.GAME_OVER) {
            gameOverScreen.draw(g, WIDTH, HEIGHT, victory, score, highScores);
        }
    }

    /** Extra info next to the HUD: Bubble Sort overtakes and the next wave countdown. */
    private void drawExtraInfo(Graphics2D g) {
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        g.setColor(new Color(150, 220, 255));
        g.drawString("Overtakes: " + enemies.getOvertakes(), 470, 26);
        if (!waves.isWaveRunning() && waves.getWave() < WaveManager.TOTAL_WAVES) {
            g.setColor(new Color(150, 240, 140));
            g.drawString(String.format("Next wave in %.0f s", Math.ceil(waves.getPauseTimer())), 790, 588);
        }
    }

    public DebugOverlay getDebug() {
        return debug;
    }
}