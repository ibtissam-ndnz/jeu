package jeu.VC;

import jeu.modele.logics.BatailleNavale;
import jeu.modele.players.Human;
import jeu.modele.players.RandomPlayer;
import jeu.modele.ships.Ship;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameController {
    private GameView view;
    private BatailleNavale game;
    private boolean placingShips = true;
    private int currentShipIndex = 0;
    private Human humanPlayer;
    private RandomPlayer computerPlayer;

    public GameController(GameView view) {
        this.view = view;
        this.humanPlayer = new Human("Joueur", new java.util.Scanner(System.in));  
        this.computerPlayer = new RandomPlayer("Ordinateur");
        this.game = new BatailleNavale(humanPlayer, computerPlayer);

        view.addStartButtonListener(new StartGameListener());
        view.addGridButtonListener(new GridClickListener());

        view.setMessage("Cliquez sur votre grille pour placer vos bateaux.");
        view.getStartButton().setEnabled(false);  // Désactive le bouton "Démarrer la partie" au début
    }

    // Classe pour gérer le clic sur les grilles du joueur
    private class GridClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!placingShips) return;

            JButton clickedButton = (JButton) e.getSource();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    if (view.getPlayerGrid()[i][j] == clickedButton) {
                        placeShip(i, j);
                        return;
                    }
                }
            }
        }
    }

    // Méthode pour placer un bateau sur la grille
    private void placeShip(int x, int y) {
        if (currentShipIndex >= humanPlayer.getShips().size()) {
            view.setMessage("Tous les bateaux sont placés. Cliquez sur 'Démarrer la partie'.");
            return;
        }

        Ship ship = humanPlayer.getShips().get(currentShipIndex);
        ship.setPosition(x, y);  // Positionne le bateau à la case sélectionnée

        // Validation du placement
        if (game.isPlacementValid(ship) == 0) {
            game.placeShip(ship);
            view.getPlayerGrid()[x][y].setBackground(Color.BLACK);
            currentShipIndex++;

            if (currentShipIndex >= humanPlayer.getShips().size()) {
                placingShips = false;
                view.setMessage("Tous les bateaux sont placés. Cliquez sur 'Démarrer la partie'.");
                view.getStartButton().setEnabled(true);  // Active le bouton "Démarrer la partie"
            } else {
                view.setMessage("Bateau placé. Placez le prochain.");
            }
        } else {
            view.setMessage("Position invalide. Essayez encore.");
        }
    }

    // Classe pour démarrer le jeu lorsque le joueur a placé tous ses bateaux
    private class StartGameListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (placingShips) {
                view.setMessage("Vous devez d'abord placer tous vos bateaux !");
                return;
            }

            view.setMessage("La partie commence ! Attaquez la grille de l'ordinateur.");
            view.addGridButtonListener(new AttackListener());
            view.getStartButton().setEnabled(false);  // Désactive le bouton "Démarrer la partie" une fois la partie commencée
        }
    }

    // Classe pour gérer les attaques du joueur sur la grille de l'ordinateur
    private class AttackListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton clickedButton = (JButton) e.getSource();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    if (view.getComputerGrid()[i][j] == clickedButton) {
                        handlePlayerAttack(i, j);
                        return;
                    }
                }
            }
        }
    }

    // Méthode pour gérer l'attaque du joueur
    private void handlePlayerAttack(int x, int y) {
        if (!game.isHitValid(x, y)) {
            view.setMessage("Vous avez déjà tiré ici. Essayez ailleurs.");
            return;
        }

        int result = game.fireShot(x, y, game.getOppositeGrid());

        if (result == 0) {
            view.getComputerGrid()[x][y].setBackground(Color.RED);
            view.setMessage("Touché !");
        } else if (result == 1) {
            view.getComputerGrid()[x][y].setBackground(Color.GREEN);
            view.setMessage("Raté !");
        } else if (result == 2) {
            view.getComputerGrid()[x][y].setBackground(Color.RED);
            view.setMessage("Coulé !");
        }

        game.changePlayer();
        handleComputerMove();
    }

    // Méthode pour gérer le tour de l'ordinateur
    private void handleComputerMove() {
        Point move = computerPlayer.chooseMove();
        int x = move.x, y = move.y;

        int result = game.fireShot(x, y, game.getOppositeGrid());

        if (result == 0) {
            view.getPlayerGrid()[x][y].setBackground(Color.RED);
            view.setMessage("L'ordinateur a touché un de vos bateaux !");
        } else if (result == 1) {
            view.getPlayerGrid()[x][y].setBackground(Color.GREEN);
            view.setMessage("L'ordinateur a raté son tir !");
        } else if (result == 2) {
            view.getPlayerGrid()[x][y].setBackground(Color.RED);
            view.setMessage("L'ordinateur a coulé un de vos bateaux !");
        }

        game.changePlayer();
    }
}

