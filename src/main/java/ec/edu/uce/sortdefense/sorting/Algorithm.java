package ec.edu.uce.sortdefense.sorting;

/**
 * The four sorting algorithms seen in class.
 * Used by the F3 debug mode to switch the algorithm live and compare the work.
 */
public enum Algorithm {
    BUBBLE("Bubble"),
    SELECTION("Selection"),
    INSERTION("Insertion"),
    SHELL("Shell");

    private final String label;

    Algorithm(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}