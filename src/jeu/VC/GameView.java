package jeu.VC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameView extends JFrame {
    private JButton[][] playerGrid;
    private JButton[][] computerGrid;
    private JButton startButton;
    private JLabel messageLabel;

    public GameView() {
        setTitle("Bataille Navale");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialisation des grilles
        JPanel gridsPanel = new JPanel(new GridLayout(1, 2));

        playerGrid = createGrid();
        computerGrid = createGrid();

        gridsPanel.add(createGridPanel(playerGrid, "Votre grille"));
        gridsPanel.add(createGridPanel(computerGrid, "Grille de l'ordinateur"));

        // Initialisation du bouton de démarrage
        startButton = new JButton("Démarrer la partie");
        startButton.setEnabled(false);  // Désactive le bouton au début

        // Initialisation de l'affichage des messages
        messageLabel = new JLabel("Cliquez sur votre grille pour placer vos bateaux.", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Ajout des composants à la fenêtre
        add(gridsPanel, BorderLayout.CENTER);
        add(messageLabel, BorderLayout.NORTH);
        add(startButton, BorderLayout.SOUTH);
    }

    // Crée une grille de boutons (10x10)
    private JButton[][] createGrid() {
        JButton[][] grid = new JButton[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                grid[i][j] = new JButton();
                grid[i][j].setPreferredSize(new Dimension(40, 40));  // Taille des boutons
                grid[i][j].setBackground(Color.CYAN);  // Couleur par défaut
            }
        }
        return grid;
    }

    // Crée un panel pour afficher une grille avec un titre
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

    // Récupère la grille du joueur
    public JButton[][] getPlayerGrid() {
        return playerGrid;
    }

    // Récupère la grille de l'ordinateur
    public JButton[][] getComputerGrid() {
        return computerGrid;
    }

    // Récupère le bouton de démarrage de la partie
    public JButton getStartButton() {
        return startButton;
    }

    // Récupère le label de message
    public JLabel getMessageLabel() {
        return messageLabel;
    }

    // Méthode pour mettre à jour l'affichage des messages
    public void setMessage(String message) {
        messageLabel.setText(message);
    }

    // Ajoute un écouteur pour le bouton de démarrage
    public void addStartButtonListener(ActionListener listener) {
        startButton.addActionListener(listener);
    }

    // Ajoute un écouteur pour les boutons de la grille
    public void addGridButtonListener(ActionListener listener) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                computerGrid[i][j].addActionListener(listener);
            }
        }
    }
}

