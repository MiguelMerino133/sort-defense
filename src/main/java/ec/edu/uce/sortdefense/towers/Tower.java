package ec.edu.uce.sortdefense.towers;

import ec.edu.uce.sortdefense.map.GameMap;

/**
 * One tower; finds the nearest enemy with one Selection Sort pass.
 *
 * @author Daniel Riofrio
 */
public class Tower {
    private final TowerType type;
    private final int col;
    private final int row;
    private final double x;
    private final double y;
    private double cooldown;

    public Tower(TowerType type, int col, int row) {
        this.type = type;
        this.col = col;
        this.row = row;
        this.x = col * GameMap.TILE + GameMap.TILE / 2.0;
        this.y = GameMap.OFFSET_Y + row * GameMap.TILE + GameMap.TILE / 2.0;
    }


}
