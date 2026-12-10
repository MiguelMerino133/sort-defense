package ec.edu.uce.sortdefense.sorting;

/**
 * Stores how much work a sorting algorithm did.
 * Comparison: two elements of the list are compared.
 * Movement: one write into the list (a swap counts as 3).
 */
public class SortStats {

    private long comparisons;
    private long movements;
    private long elapsedNanos;

    public void addComparison() {
        comparisons++;
    }

    public void addMovements(int amount) {
        movements += amount;
    }

    public void setElapsedNanos(long elapsedNanos) {
        this.elapsedNanos = Math.max(0L, elapsedNanos);
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getMovements() {
        return movements;
    }

    public long getElapsedNanos() {
        return elapsedNanos;
    }

    public void reset() {
        comparisons = 0;
        movements = 0;
        elapsedNanos = 0L;
    }

    @Override
    public String toString() {
        double elapsedMs = elapsedNanos / 1_000_000.0;
        return "comp=" + comparisons + " mov=" + movements + String.format(" time=%.3fms", elapsedMs);
    }
}