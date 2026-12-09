package ec.edu.uce.sortdefense.core;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * The heart of the game. For now it only shows a temporary screen to test the window
 * and the game loop. When every team member has uploaded their system, it will own
 * all of them, call update() and draw() on each one, and sort enemies by Y with Insertion Sort.
 *
 * @author Miguel Merino
 */
public class GamePanel extends JPanel {

    public static final int WIDTH = 960;
    public static final int HEIGHT = 680;

    private double elapsed;
    private int frames;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setFocusable(true);
        setBackground(new Color(20, 30, 45));
    }

    /** One step of the game. dt = seconds since the last step. */
    public void tick(double dt) {
        elapsed += dt;
        frames++;
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 48));
        g.setColor(new Color(255, 214, 10));
        g.drawString("SORT DEFENSE", 300, 260);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 20));
        g.setColor(Color.WHITE);
        g.drawString("Game loop test - waiting for the team systems", 260, 320);
        g.drawString(String.format("Time: %.1f s   Frames: %d   FPS: %.0f", elapsed, frames,
                elapsed > 0 ? frames / elapsed : 0), 290, 360);
    }
}