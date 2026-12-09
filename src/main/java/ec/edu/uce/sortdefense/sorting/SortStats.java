package ec.edu.uce.sortdefense.sorting;

/**
 * Stores how much work a sorting algorithm did.
 * Comparison: two elements of the list are compared.
 * Movement: one write into the list (a swap counts as 3).
 */
public class SortStats {

    private long comparisons;
    private long movements;

    public void addComparison() {
        comparisons++;
    }

    public void addMovements(int amount) {
        movements += amount;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getMovements() {
        return movements;
    }

    public void reset() {
        comparisons = 0;
        movements = 0;
    }

    @Override
    public String toString() {
        return "comp=" + comparisons + " mov=" + movements;
    }
}