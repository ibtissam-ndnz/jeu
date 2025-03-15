package jeu.VC;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameView extends JFrame {
    private JButton[][] buttons;
    private JLabel statusLabel;
    private JButton shootButton;
    private int shootX = -1;//aucune case encore selectionné
    private int shootY = -1;

    public GameView() {
        setTitle("Bataille Navale");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(10, 10));
        buttons = new JButton[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                buttons[i][j] = new JButton("~"); //tous les boutons initialisés à ~
                buttons[i][j].setPreferredSize(new Dimension(40, 40));
                final int x = i; 
                final int y = j; 
                buttons[i][j].addActionListener(e -> {
                    // Mise à jour les coordonnées de la case sélectionnée
                    shootX = x;
                    shootY = y;
                });
                
                boardPanel.add(buttons[i][j]);
            
            }
        }

        statusLabel = new JLabel("Tour du joueur humain");
        add(statusLabel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);

        // Bouton de tir
        shootButton = new JButton("Tire");
        add(shootButton, BorderLayout.SOUTH);

        pack();
        setVisible(true);
    }

    // mise à jour de l'affichage du bouton (pour représenter un tir manqué ou réussi)
    public void updateButton(int x, int y, String text) {
        buttons[x][y].setText(text);
    }

    public void setStatus(String status) {
        statusLabel.setText(status);
    }

    public void addShootButtonListener(ActionListener listener) {
        shootButton.addActionListener(listener);
    }

    public int getShootX() {
        return shootX;
    }

    public int getShootY() {
        return shootY;
    }
}

