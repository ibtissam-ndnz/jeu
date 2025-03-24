package jeu.modele.players;

import jeu.modele.logics.*;
import jeu.modele.ships.*;
import java.awt.Point;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Random;

/**
 * Représente l'ordinateur qui choisit ses actions de manière aléatoire.
 */
public class RandomPlayer extends AbstractPlayer {

    private Set<Point> attackedPositions;  // Ensemble des positions déjà attaquées
    private Random random;                 // Objet Random pour les choix aléatoires

    /**
     * Constructeur d'un joueur aléatoire.
     */
    public RandomPlayer() {
        super("Joueur aléatoire");
        this.attackedPositions = new HashSet<>();
        this.random = new Random();
    }

    /**
     * Le joueur attaque un autre joueur de manière aléatoire.
     * @param game Le jeu BatailleNavale.
     */
    @Override
    public void attack(BatailleNavale game) {
        Point p = chooseMove();

        while (!game.isHitValid(p.x,p.y))  {
            p = chooseMove();
        }

        int status = game.fireShot(p.x, p.y, game.getOppositeGrid());
        handleAttackResult(status, game, p);  

    }

    /**
     * Le joueur choisit un coup aléatoire pour attaquer.
     * @return Un point choisi aléatoirement sur la grille.
     */
    @Override
    public Point chooseMove() {
        int x = random.nextInt(10);
        int y = random.nextInt(10);
        return new Point(x, y);
    }

    /**
     * Le joueur place ses navires de manière aléatoire sur la grille.
     * @param game Le jeu BatailleNavale.
     */
    @Override
    public void placeShips(BatailleNavale game) {
        if (ships.isEmpty()) {
            initialiseShips();
        }

        for (Ship ship : ships) {
            boolean placed = false;
            while (!placed) {
                int x = random.nextInt(10);
                int y = random.nextInt(10);
                int direction = random.nextInt(2);
                ship.setPosition(x, y);
                ship.setDirection(direction);

                if (game.isPlacementValid(ship) == 0) {
                    game.placeShip(ship);
                    placed = true;
                }
            }
        }
    }
}

