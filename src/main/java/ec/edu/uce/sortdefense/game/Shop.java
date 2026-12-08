package ec.edu.uce.sortdefense.game;

import ec.edu.uce.sortdefense.towers.TowerType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Manages the tower shop sorted by tower cost using Insertion Sort.
 *
 * @author Camila Narvaez
 */
public class Shop {

    private final List<TowerType> availableTowers = new ArrayList<>();
    private TowerType selectedTower;

    public Shop() {
        availableTowers.addAll(Arrays.asList(TowerType.values()));
        sortTowersByPrice();
        if (!availableTowers.isEmpty()) {
            selectedTower = availableTowers.get(0);
        }
    }

    public void sortTowersByPrice() {
        Comparator<TowerType> byPrice = Comparator.comparingInt(TowerType::getCost);
        for (int i = 1; i < availableTowers.size(); i++) {
            TowerType key = availableTowers.get(i);
            int j = i - 1;
            while (j >= 0 && byPrice.compare(availableTowers.get(j), key) > 0) {
                availableTowers.set(j + 1, availableTowers.get(j));
                j--;
            }
            availableTowers.set(j + 1, key);
        }
    }

    public List<TowerType> getAvailableTowers() {
        return availableTowers;
    }

    public TowerType getSelectedTower() {
        return selectedTower;
    }

    public void selectTower(TowerType type) {
        if (type != null && availableTowers.contains(type)) {
            this.selectedTower = type;
        }
    }

    public boolean purchaseSelectedTower(Economy economy) {
        if (economy == null || selectedTower == null) {
            return false;
        }
        return economy.spend(selectedTower.getCost());
    }
}