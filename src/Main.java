import engine.CamomilePanel;
import engine.Engine;

import javax.swing.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Camomile");

        Engine engine = new Engine();
        JPanel gamePanel = CamomilePanel.getCamomilePanel();

        window.add(gamePanel);
        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.setFocusable(true);
        gamePanel.requestFocusInWindow();

        engine.setupGame();
        engine.startGame();
    }
}