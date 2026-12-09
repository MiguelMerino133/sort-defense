package ec.edu.uce.sortdefense.core;

import javax.swing.Timer;

/**
 * The game loop: about 60 times per second it updates the game and redraws the screen,
 * like the pages of a flip book. A Swing Timer is used so everything runs on the same
 * thread as the drawing (no concurrency problems).
 *
 * @author Miguel Merino
 */
public class GameLoop {

    private static final int FRAME_MS = 16;
    private static final double MAX_STEP = 0.05;

    private final GamePanel panel;
    private long lastTime;

    public GameLoop(GamePanel panel) {
        this.panel = panel;
    }

    public void start() {
        lastTime = System.nanoTime();
        Timer timer = new Timer(FRAME_MS, e -> {
            long now = System.nanoTime();
            double dt = Math.min((now - lastTime) / 1_000_000_000.0, MAX_STEP);
            lastTime = now;
            panel.tick(dt);
            panel.repaint();
        });
        timer.start();
    }
}