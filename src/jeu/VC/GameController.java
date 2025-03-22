package jeu.VC;

import jeu.VC.GameView;
import jeu.modele.players.*;
import jeu.modele.logics.BatailleNavale;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.util.Scanner;

public class GameController {
    private GameView view;
    private Player humanPlayer;
    private Player computerPlayer;
    private BatailleNavale game;

    public GameController(GameView view) {
        this.view = view;
        this.humanPlayer = new Human("Joueur", new Scanner(System.in)); 
	this.computerPlayer = new RandomPlayer();
        this.game = new BatailleNavale(humanPlayer, computerPlayer);

        view.addStartButtonListener(e -> startGame());
        view.addGridButtonListener(new PlayerMoveListener());
    }

    private void startGame() {
        humanPlayer.placeShips(game);
        computerPlayer.placeShips(game);
        JOptionPane.showMessageDialog(view, "La partie commence !");
    }

    private class PlayerMoveListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = (JButton) e.getSource();
            int x = -1, y = -1;

            JButton[][] grid = view.getComputerGrid();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    if (grid[i][j] == button) {
                        x = i;
                        y = j;
                        break;
                    }
                }
            }

            if (x != -1 && y != -1) {
                Point attackPoint = new Point(x, y);
                int result = game.fireShot(x, y, game.getOppositeGrid());

                if (result == 0) {
                    button.setBackground(java.awt.Color.RED);
                } else if (result == 1) {
                    button.setBackground(java.awt.Color.GREEN);
                } else if (result == 2) {
                    button.setBackground(java.awt.Color.BLACK);
                    JOptionPane.showMessageDialog(view, "Bateau coulé !");
                }

                if (game.isOver()) {
                    JOptionPane.showMessageDialog(view, "Vous avez gagné !");
                } else {
                    game.changePlayer();
                    computerMove();
                }
            }
        }
    }

    private void computerMove() {
        Point attackPoint = computerPlayer.chooseMove();
        int result = game.fireShot(attackPoint.x, attackPoint.y, game.getOppositeGrid());

        JButton[][] playerGrid = view.getPlayerGrid();
        JButton button = playerGrid[attackPoint.x][attackPoint.y];

        if (result == 0) {
            button.setBackground(java.awt.Color.RED);
        } else if (result == 1) {
            button.setBackground(java.awt.Color.GREEN);
        } else if (result == 2) {
            button.setBackground(java.awt.Color.BLACK);
            JOptionPane.showMessageDialog(view, "L'ordinateur a coulé un de vos bateaux !");
        }

        if (game.isOver()) {
            JOptionPane.showMessageDialog(view, "L'ordinateur a gagné !");
        } else {
            game.changePlayer();
        }
    }
}

