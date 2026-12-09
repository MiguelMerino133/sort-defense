package ec.edu.uce.sortdefense.core;

import javax.swing.JFrame;

/**
 * The game window. It only holds the GamePanel and starts the game loop.
 *
 * @author Miguel Merino
 */
public class GameWindow extends JFrame {

    public GameWindow() {
        super("Sort Defense");
        GamePanel panel = new GamePanel();
        add(panel);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        panel.requestFocusInWindow();
        new GameLoop(panel).start();
    }
}