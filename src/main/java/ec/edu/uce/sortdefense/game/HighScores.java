package ec.edu.uce.sortdefense.game;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores and displays the top high scores sorted from highest to lowest.
 *
 * @author Camila Narvaez
 */
public class HighScores {

    public static final int MAX_ENTRIES = 5;

    private final List<Integer> scores = new ArrayList<>();

    public void addScore(int score) {
        if (score < 0) {
            return;
        }
        scores.add(score);
        scores.sort(Collections.reverseOrder());
        if (scores.size() > MAX_ENTRIES) {
            scores.subList(MAX_ENTRIES, scores.size()).clear();
        }
    }

    public List<Integer> getScores() {
        return Collections.unmodifiableList(scores);
    }

    public void draw(Graphics2D g, int width, int startY) {
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.setColor(new Color(255, 215, 100));
        drawCenteredText(g, "HIGH SCORES", width, startY);

        g.setFont(new Font("SansSerif", Font.PLAIN, 16));
        g.setColor(Color.WHITE);

        if (scores.isEmpty()) {
            drawCenteredText(g, "No scores recorded yet", width, startY + 30);
            return;
        }

        for (int i = 0; i < scores.size(); i++) {
            String line = (i + 1) + ". " + scores.get(i) + " pts";
            drawCenteredText(g, line, width, startY + 30 + i * 24);
        }
    }

    private void drawCenteredText(Graphics2D g, String text, int width, int y) {
        FontMetrics fm = g.getFontMetrics();
        int x = (width - fm.stringWidth(text)) / 2;
        g.drawString(text, x, y);
    }
}