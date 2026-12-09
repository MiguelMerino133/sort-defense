package ec.edu.uce.sortdefense.map;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * The game map: a grid of tiles. Some tiles are path (enemies walk there),
 * the rest are grass, where the player can build towers.
 *
 * @author Erick Oña
 */
public class GameMap {

    public static final int TILE = 40;
    public static final int COLS = 24;
    public static final int ROWS = 14;
    public static final int OFFSET_Y = 40;

    /** Path corners in tile coordinates (col, row). The enemies walk from the first to the last. */
    private static final int[][] WAYPOINTS = {
            {0, 3}, {6, 3}, {6, 10}, {12, 10}, {12, 2}, {18, 2}, {18, 8}, {23, 8}
    };

    private final boolean[][] pathTiles = new boolean[COLS][ROWS];
    private final boolean[][] occupied = new boolean[COLS][ROWS];
    private final Path path = new Path();

    public GameMap() {
        for (int i = 0; i < WAYPOINTS.length; i++) {
            int col = WAYPOINTS[i][0];
            int row = WAYPOINTS[i][1];
            path.addPoint(col * TILE + TILE / 2.0, OFFSET_Y + row * TILE + TILE / 2.0);
            if (i > 0) {
                markPath(WAYPOINTS[i - 1][0], WAYPOINTS[i - 1][1], col, row);
            }
        }
    }

    private void markPath(int c1, int r1, int c2, int r2) {
        for (int c = Math.min(c1, c2); c <= Math.max(c1, c2); c++) {
            for (int r = Math.min(r1, r2); r <= Math.max(r1, r2); r++) {
                pathTiles[c][r] = true;
            }
        }
    }

    public Path getPath() {
        return path;
    }

    public boolean isInside(int col, int row) {
        return col >= 0 && col < COLS && row >= 0 && row < ROWS;
    }

    /** A tower can be built on grass that is not already used. */
    public boolean isBuildable(int col, int row) {
        return isInside(col, row) && !pathTiles[col][row] && !occupied[col][row];
    }

    public void setOccupied(int col, int row) {
        occupied[col][row] = true;
    }

    public void draw(Graphics2D g) {
        for (int c = 0; c < COLS; c++) {
            for (int r = 0; r < ROWS; r++) {
                int x = c * TILE;
                int y = OFFSET_Y + r * TILE;
                if (pathTiles[c][r]) {
                    g.setColor(new Color(205, 175, 120));
                } else {
                    g.setColor((c + r) % 2 == 0 ? new Color(96, 158, 74) : new Color(88, 150, 68));
                }
                g.fillRect(x, y, TILE, TILE);
            }
        }
        int endCol = WAYPOINTS[WAYPOINTS.length - 1][0];
        int endRow = WAYPOINTS[WAYPOINTS.length - 1][1];
        int cx = endCol * TILE;
        int cy = OFFSET_Y + endRow * TILE;
        g.setColor(new Color(140, 140, 150));
        g.fillRect(cx - 4, cy - 30, TILE + 4, TILE + 30);
        g.setColor(new Color(180, 50, 50));
        g.fillPolygon(new int[]{cx - 8, cx + TILE / 2, cx + TILE + 4}, new int[]{cy - 30, cy - 52, cy - 30}, 3);
    }
}
