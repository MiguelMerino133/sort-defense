package ec.edu.uce.sortdefense.game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

/**
 * Draws the top HUD bar displaying wave progress, castle lives, and coins.
 *
 * @author Camila Narvaez
 */
public class Hud {

    public static final int BAR_HEIGHT = 40;

    public void draw(Graphics2D g, int width, int currentWave, int totalWaves, int lives, int coins) {
        g.setColor(new Color(28, 34, 48, 230));
        g.fillRect(0, 0, width, BAR_HEIGHT);

        g.setColor(new Color(90, 110, 145));
        g.drawLine(0, BAR_HEIGHT, width, BAR_HEIGHT);

        g.setFont(new Font("SansSerif", Font.BOLD, 15));

        g.setColor(new Color(135, 206, 250));
        g.drawString("Wave: " + currentWave + " / " + totalWaves, 20, 26);

        g.setColor(new Color(255, 130, 150));
        g.drawString("Lives: " + lives, 200, 26);

        g.setColor(new Color(255, 215, 100));
        g.drawString("Coins: " + coins, 350, 26);

        g.setColor(new Color(200, 210, 225));
        g.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g.drawString("[R] Ranges   [F3] Sort Stats   [1-4] Algorithm", width - 310, 25);
    }
}