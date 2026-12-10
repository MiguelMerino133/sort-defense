package ec.edu.uce.sortdefense.game;

import ec.edu.uce.sortdefense.sorting.DebugOverlay;
import ec.edu.uce.sortdefense.sorting.SortStats;
import ec.edu.uce.sortdefense.sorting.SortingAlgorithms;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Stores and displays the top 5 scores, sorted from highest to lowest.
 * The scores are saved in a text file, so they are kept after closing the game.
 *
 * Why Insertion Sort: the list is already sorted, so a new score is added at the end
 * and moves left until it finds its place. That is a single Insertion Sort step.
 *
 * @author Camila Narvaez
 */
public class HighScores {

    public static final int MAX_ENTRIES = 5;
    private static final Path FILE = Path.of("highscores.txt");

    private final List<Integer> scores = new ArrayList<>();
    private final DebugOverlay debug;

    public HighScores(DebugOverlay debug) {
        this.debug = debug;
        load();
    }

    /** Adds a new score, keeps only the best 5 and saves them in the file. */
    public void addScore(int score) {
        if (score < 0) {
            return;
        }
        scores.add(score);
        SortStats stats = SortingAlgorithms.insertionSort(scores, Comparator.reverseOrder());
        debug.record("High scores", "Insertion", stats);
        keepBest();
        save();
    }

    public List<Integer> getScores() {
        return Collections.unmodifiableList(scores);
    }

    /** Draws the high scores table centered on the screen. */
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

    private void keepBest() {
        if (scores.size() > MAX_ENTRIES) {
            scores.subList(MAX_ENTRIES, scores.size()).clear();
        }
    }

    /** Reads the saved scores. If the file does not exist yet, the table starts empty. */
    private void load() {
        try {
            if (Files.exists(FILE)) {
                for (String line : Files.readAllLines(FILE)) {
                    if (!line.isBlank()) {
                        scores.add(Integer.parseInt(line.trim()));
                    }
                }
                SortingAlgorithms.insertionSort(scores, Comparator.reverseOrder());
                keepBest();
            }
        } catch (IOException | NumberFormatException e) {
            scores.clear();
        }
    }

    /** Writes the scores, one per line. If saving fails, the game keeps running. */
    private void save() {
        List<String> lines = new ArrayList<>();
        for (int s : scores) {
            lines.add(String.valueOf(s));
        }
        try {
            Files.write(FILE, lines);
        } catch (IOException e) {
            System.out.println("Could not save high scores: " + e.getMessage());
        }
    }
}