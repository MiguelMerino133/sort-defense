package ec.edu.uce.sortdefense.sorting;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * F3 debug mode: shows, live, how many comparisons and movements each game system did.
 * This is how we show the teacher that the algorithms are really working inside the game.
 *
 * @author Miguel Merino
 */
public class DebugOverlay {

    private final Map<String, String> algorithms = new LinkedHashMap<>();
    private final Map<String, SortStats> lastStats = new LinkedHashMap<>();
    private boolean visible;

    /** Each system calls this after sorting, with a short name and the algorithm used. */
    public void record(String system, String algorithm, SortStats stats) {
        algorithms.put(system, algorithm);
        lastStats.put(system, stats);
    }

    public void toggle() {
        visible = !visible;
    }

    public boolean isVisible() {
        return visible;
    }

    public void draw(Graphics2D g, int x, int y, String renderAlgorithm) {
        if (!visible) {
            return;
        }
        int width = 660;
        int height = 46 + lastStats.size() * 22 + 26;
        g.setColor(new Color(0, 0, 0, 190));
        g.fillRoundRect(x, y, width, height, 12, 12);
        g.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
        g.setColor(Color.YELLOW);
        g.drawString("F3 DEBUG - sorting work in the last update", x + 12, y + 22);
        g.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        int row = y + 46;
        for (Map.Entry<String, SortStats> entry : lastStats.entrySet()) {
            SortStats s = entry.getValue();
            String line = String.format("%-17s %-10s comp=%-6d mov=%-6d",
                    entry.getKey(), algorithms.get(entry.getKey()), s.getComparisons(), s.getMovements());
            g.setColor(Color.WHITE);
            g.drawString(line, x + 12, row);
            row += 22;
        }
        g.setColor(new Color(150, 220, 255));
        g.drawString("Keys 1-4: render sort = " + renderAlgorithm + " (1 Bubble 2 Selection 3 Insertion 4 Shell)",
                x + 12, row + 4);
    }
}