package ec.edu.uce.sortdefense;

import ec.edu.uce.sortdefense.core.GameWindow;

import javax.swing.SwingUtilities;

/**
 * Entry point of Sort Defense.
 *
 * @author Miguel Merino
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameWindow::new);
    }
}