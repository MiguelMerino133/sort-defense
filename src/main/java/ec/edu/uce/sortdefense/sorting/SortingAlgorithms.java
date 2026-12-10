package ec.edu.uce.sortdefense.sorting;

import java.util.Comparator;
import java.util.List;

/**
 * The four sorting algorithms from Activity 3, adapted to sort lists of game objects.
 * Instead of comparing numbers with ">", they compare objects with a Comparator
 * (for example: compare two enemies by their position).
 *
 * Counting criterion (same as the report):
 * - Comparison: each call to cmp.compare(a, b).
 * - Movement: each write into the list. A swap counts as 3.
 *   In Insertion and Shell: 1 to save the key, 1 per shift, 1 to place the key.
 */
public final class SortingAlgorithms {

    private SortingAlgorithms() {
    }

    /** Insertion Sort: best when the list is small or almost sorted. */
    public static <T> SortStats insertionSort(List<T> list, Comparator<? super T> cmp) {
        long startTime = System.nanoTime();
        SortStats stats = new SortStats();
        for (int i = 1; i < list.size(); i++) {
            T key = list.get(i);
            stats.addMovements(1);
            int j = i - 1;
            while (j >= 0) {
                stats.addComparison();
                if (cmp.compare(list.get(j), key) > 0) {
                    list.set(j + 1, list.get(j));
                    stats.addMovements(1);
                    j--;
                } else {
                    break;
                }
            }
            list.set(j + 1, key);
            stats.addMovements(1);
        }
        stats.setElapsedNanos(System.nanoTime() - startTime);
        return stats;
    }

    /**
     * One pass of Selection Sort: finds the position of the smallest element.
     * Used when we only need the minimum (for example, the nearest enemy).
     * Returns -1 when the list is empty.
     */
    public static <T> int selectMinIndex(List<T> list, Comparator<? super T> cmp, SortStats stats) {
        if (list.isEmpty()) {
            return -1;
        }
        int minIndex = 0;
        for (int j = 1; j < list.size(); j++) {
            stats.addComparison();
            if (cmp.compare(list.get(j), list.get(minIndex)) < 0) {
                minIndex = j;
            }
        }
        return minIndex;
    }

    /**
     * One pass of Bubble Sort: compares neighbors and swaps them when they are in the wrong order.
     * Used for overtaking: an enemy can only pass the one directly in front of it.
     */
    public static <T> SortStats bubblePass(List<T> list, Comparator<? super T> cmp) {
        long startTime = System.nanoTime();
        SortStats stats = new SortStats();
        for (int j = 0; j < list.size() - 1; j++) {
            stats.addComparison();
            if (cmp.compare(list.get(j), list.get(j + 1)) > 0) {
                swap(list, j, j + 1);
                stats.addMovements(3);
            }
        }
        stats.setElapsedNanos(System.nanoTime() - startTime);
        return stats;
    }

    /** Shell Sort with gaps n/2, n/4, ..., 1: best for big random lists sorted once. */
    public static <T> SortStats shellSort(List<T> list, Comparator<? super T> cmp) {
        long startTime = System.nanoTime();
        SortStats stats = new SortStats();
        int n = list.size();
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                T temp = list.get(i);
                stats.addMovements(1);
                int j = i;
                while (j >= gap) {
                    stats.addComparison();
                    if (cmp.compare(list.get(j - gap), temp) > 0) {
                        list.set(j, list.get(j - gap));
                        stats.addMovements(1);
                        j -= gap;
                    } else {
                        break;
                    }
                }
                list.set(j, temp);
                stats.addMovements(1);
            }
        }
        stats.setElapsedNanos(System.nanoTime() - startTime);
        return stats;
    }

    /** Full Bubble Sort with early exit (used by the F3 comparison mode). */
    public static <T> SortStats bubbleSort(List<T> list, Comparator<? super T> cmp) {
        long startTime = System.nanoTime();
        SortStats stats = new SortStats();
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                stats.addComparison();
                if (cmp.compare(list.get(j), list.get(j + 1)) > 0) {
                    swap(list, j, j + 1);
                    stats.addMovements(3);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        stats.setElapsedNanos(System.nanoTime() - startTime);
        return stats;
    }

    /** Full Selection Sort (used by the F3 comparison mode). */
    public static <T> SortStats selectionSort(List<T> list, Comparator<? super T> cmp) {
        long startTime = System.nanoTime();
        SortStats stats = new SortStats();
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                stats.addComparison();
                if (cmp.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(list, i, minIndex);
                stats.addMovements(3);
            }
        }
        stats.setElapsedNanos(System.nanoTime() - startTime);
        return stats;
    }

    /** Sorts the list with the chosen algorithm (F3 mode lets the player switch it). */
    public static <T> SortStats sort(Algorithm algorithm, List<T> list, Comparator<? super T> cmp) {
        return switch (algorithm) {
            case BUBBLE -> bubbleSort(list, cmp);
            case SELECTION -> selectionSort(list, cmp);
            case INSERTION -> insertionSort(list, cmp);
            case SHELL -> shellSort(list, cmp);
        };
    }

    private static <T> void swap(List<T> list, int a, int b) {
        T temp = list.get(a);
        list.set(a, list.get(b));
        list.set(b, temp);
    }
}