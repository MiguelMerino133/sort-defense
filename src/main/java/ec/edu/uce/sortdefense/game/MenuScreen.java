package ec.edu.uce.sortdefense.game;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

/**
 * Draws the start menu screen for Sort Defense.
 *
 * @author Camila Narvaez
 */
public class MenuScreen {

    public void draw(Graphics2D g, int width, int height) {
        g.setColor(new Color(22, 27, 38));
        g.fillRect(0, 0, width, height);

        g.setFont(new Font("SansSerif", Font.BOLD, 44));
        g.setColor(new Color(135, 206, 250));
        drawCenteredText(g, "SORT DEFENSE", width, height / 2 - 70);

        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g.setColor(new Color(220, 228, 240));
        drawCenteredText(g, "Tower Defense powered by Bubble, Selection, Insertion & Shell Sort", width, height / 2 - 20);

        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        g.setColor(new Color(255, 182, 193));
        drawCenteredText(g, "Press ENTER to Start", width, height / 2 + 45);

        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g.setColor(new Color(170, 180, 195));
        drawCenteredText(g, "Defend the castle through 5 waves - Do not let 20 enemies pass!", width, height / 2 + 95);
    }

    private void drawCenteredText(Graphics2D g, String text, int width, int y) {
        FontMetrics fm = g.getFontMetrics();
        int x = (width - fm.stringWidth(text)) / 2;
        g.drawString(text, x, y);
    }
}