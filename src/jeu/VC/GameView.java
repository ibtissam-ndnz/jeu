package jeu.VC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameView extends JFrame {
    private JButton[][] playerGrid;
    private JButton[][] computerGrid;
    private JButton startButton;

    public GameView() {
        setTitle("Bataille Navale");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel gridsPanel = new JPanel(new GridLayout(1, 2));
        
        playerGrid = createGrid();
        computerGrid = createGrid();

        gridsPanel.add(createGridPanel(playerGrid, "Votre grille"));
        gridsPanel.add(createGridPanel(computerGrid, "Grille de l'ordinateur"));

        startButton = new JButton("Démarrer la partie");

        add(gridsPanel, BorderLayout.CENTER);
        add(startButton, BorderLayout.SOUTH);
    }

    private JButton[][] createGrid() {
        JButton[][] grid = new JButton[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                grid[i][j] = new JButton();
            }
        }
        return grid;
    }

    private JPanel createGridPanel(JButton[][] grid, String title) {
        JPanel panel = new JPanel(new GridLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                panel.add(grid[i][j]);
            }
        }
        return panel;
    }

    public JButton[][] getPlayerGrid() {
        return playerGrid;
    }

    public JButton[][] getComputerGrid() {
        return computerGrid;
    }

    public void addStartButtonListener(ActionListener listener) {
        startButton.addActionListener(listener);
    }

    public void addGridButtonListener(ActionListener listener) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                computerGrid[i][j].addActionListener(listener);
            }
        }
    }
}

