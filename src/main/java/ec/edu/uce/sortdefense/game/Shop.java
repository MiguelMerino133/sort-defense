package ec.edu.uce.sortdefense.game;

import ec.edu.uce.sortdefense.sorting.DebugOverlay;
import ec.edu.uce.sortdefense.sorting.SortStats;
import ec.edu.uce.sortdefense.sorting.SortingAlgorithms;
import ec.edu.uce.sortdefense.towers.TowerType;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * The tower shop at the bottom of the screen, sorted by price using Insertion Sort.
 * The list is small, and Insertion was the fastest algorithm with few elements in our benchmark.
 *
 * @author Camila Narvaez
 */
public class Shop {

    public static final int TOP = 600;
    private static final int BUTTON_WIDTH = 180;

    private final List<TowerType> availableTowers = new ArrayList<>(Arrays.asList(TowerType.values()));
    private final DebugOverlay debug;
    private TowerType selectedTower;

    public Shop(DebugOverlay debug) {
        this.debug = debug;
        sortTowersByPrice();
        selectedTower = availableTowers.get(0);
    }

    public void sortTowersByPrice() {
        Comparator<TowerType> byPrice = Comparator.comparingInt(TowerType::getCost);
        SortStats stats = SortingAlgorithms.insertionSort(availableTowers, byPrice);
        debug.record("Shop by price", "Insertion", stats);
    }

    public List<TowerType> getAvailableTowers() {
        return Collections.unmodifiableList(availableTowers);
    }

    public TowerType getSelectedTower() {
        return selectedTower;
    }

    public void selectTower(TowerType type) {
        if (type != null && availableTowers.contains(type)) {
            selectedTower = type;
        }
    }

    /** Pays for the selected tower. Returns false if there are not enough coins. */
    public boolean purchaseSelectedTower(Economy economy) {
        if (economy == null || selectedTower == null) {
            return false;
        }
        return economy.spend(selectedTower.getCost());
    }

    /** Selects a tower when the click is on a shop button. Returns true if the click was on the shop bar. */
    public boolean handleClick(int x, int y) {
        if (y < TOP) {
            return false;
        }
        for (int i = 0; i < availableTowers.size(); i++) {
            int left = 20 + i * (BUTTON_WIDTH + 15);
            if (x >= left && x <= left + BUTTON_WIDTH) {
                selectTower(availableTowers.get(i));
                return true;
            }
        }
        return true;
    }

    /** Draws the shop bar; prices the player cannot pay are shown in red. */
    public void draw(Graphics2D g, int coins) {
        g.setColor(new Color(30, 30, 40));
        g.fillRect(0, TOP, 960, 80);
        for (int i = 0; i < availableTowers.size(); i++) {
            TowerType t = availableTowers.get(i);
            int left = 20 + i * (BUTTON_WIDTH + 15);
            boolean affordable = coins >= t.getCost();
            g.setColor(t == selectedTower ? new Color(90, 110, 170) : new Color(60, 70, 100));
            g.fillRoundRect(left, TOP + 12, BUTTON_WIDTH, 56, 10, 10);
            if (t == selectedTower) {
                g.setColor(Color.YELLOW);
                g.drawRoundRect(left, TOP + 12, BUTTON_WIDTH, 56, 10, 10);
            }
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
            g.setColor(Color.WHITE);
            g.drawString(t.getLabel(), left + 12, TOP + 34);
            g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            g.setColor(affordable ? new Color(255, 214, 10) : new Color(200, 90, 90));
            g.drawString(t.getCost() + " coins  |  dmg " + t.getDamage(), left + 12, TOP + 56);
        }
        g.setColor(new Color(200, 200, 200));
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        g.drawString("Click a tower, then click on grass to build", 620, TOP + 36);
        g.drawString("R: show ranges   F3: sorting debug", 620, TOP + 56);
    }
}