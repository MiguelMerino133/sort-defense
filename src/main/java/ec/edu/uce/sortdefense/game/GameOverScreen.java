package ec.edu.uce.sortdefense.game;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

/**
 * Draws the victory or defeat screen along with high scores.
 *
 * @author Camila Narvaez
 */
public class GameOverScreen {

    public void draw(Graphics2D g, int width, int height, boolean victory, int score, HighScores highScores) {
        g.setColor(new Color(15, 18, 26, 220));
        g.fillRect(0, 0, width, height);

        g.setFont(new Font("SansSerif", Font.BOLD, 42));
        if (victory) {
            g.setColor(new Color(120, 230, 170));
            drawCenteredText(g, "VICTORY!", width, 130);
        } else {
            g.setColor(new Color(255, 120, 140));
            drawCenteredText(g, "GAME OVER", width, 130);
        }

        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.setColor(Color.WHITE);
        drawCenteredText(g, "Final Score: " + score, width, 180);

        if (highScores != null) {
            highScores.draw(g, width, 235);
        }

        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.setColor(new Color(135, 206, 250));
        drawCenteredText(g, "Press ENTER or R to Play Again", width, height - 70);
    }

    private void drawCenteredText(Graphics2D g, String text, int width, int y) {
        FontMetrics fm = g.getFontMetrics();
        int x = (width - fm.stringWidth(text)) / 2;
        g.drawString(text, x, y);
    }
}