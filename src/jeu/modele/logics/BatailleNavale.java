package jeu.modele.logics;

import jeu.modele.iterators.*;
import jeu.modele.ships.*;
import jeu.modele.players.*;
import java.util.List;
import java.awt.Point;
import jeu.util.*;

/**
 * Classe représentant le jeu de la bataille navale entre deux joueurs.
 * Elle gère l'état du jeu, les actions des joueurs et la logique de jeu, y compris
 * la gestion des tirs, des placements de navires et de la fin de la partie.
 */
public class BatailleNavale extends AbstractModeleEcoutable {

    /**
     * Taille du grille de jeu (10x10)
     */
    public static final int SIZE = 10;

    /**
     * Joueur 1 
     */
    public Player player1;

    /**
     * Joueur 2 
     */
    public Player player2;

    /**
     * Grille du joueur 1
     */
    public Grid grid1;

    /**
     * Grille du joueur 2
     */
    public Grid grid2;

    /**
     * Le joueur courant
     */
    public Player currentPlayer;

    /**
     * Constructeur de la classe BatailleNavale.
     * Initialise les deux joueurs et leurs grilles.
     * Le joueur 1 commence la partie.
     * 
     * @param player1 Le premier joueur
     * @param player2 Le deuxième joueur
     */
    public BatailleNavale(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.grid1 = new Grid();
        this.grid2 = new Grid();
        this.currentPlayer = player1;
    }

    /**
     * @return Le joueur 1.
     */
    public Player getPlayer1() {
        return this.player1;
    }

    /**
     * Modifie le joueur 1 et notifie du changement.
     * 
     * @param player1 Le nouveau joueur 1.
     */
    public void setPlayer1(Player player1) {
        this.player1 = player1;
        fireChangement();
    }

    /**
     * @return Le joueur 2.
     */
    public Player getPlayer2() {
        return this.player2;
    }

    /**
     * Modifie le joueur 2 et notifie du changement.
     * 
     * @param player2 Le nouveau joueur 2.
     */
    public void setPlayer2(Player player2) {
        this.player2 = player2;
        fireChangement();
    }

    /**
     * @return La grille du joueur 1.
     */
    public Grid getGrid1() {
        return this.grid1;
    }

    /**
     * Modifie la grille du joueur 1 et notifie du changement.
     * 
     * @param grid1 La nouvelle grille pour le joueur 1.
     */
    public void setGrid1(Grid grid1) {
        this.grid1 = grid1;
        fireChangement();
    }

    /**
     * @return La grille du joueur 2.
     */
    public Grid getGrid2() {
        return this.grid2;
    }

    /**
     * Modifie la grille du joueur 2 et notifie du changement.
     * 
     * @param grid2 La nouvelle grille pour le joueur 2.
     */
    public void setGrid2(Grid grid2) {
        this.grid2 = grid2;
        fireChangement();
    }

    /**
     * @return Le joueur actuel dont c'est le tour de jouer.
     */
    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    /**
     * Modifie le joueur actuel et notifie du changement.
     * 
     * @param currentPlayer Le nouveau joueur actif.
     */
    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
        fireChangement();
    }

    /**
     * @return La grille du joueur actuel.
     */
    public Grid getCurrentGrid() {
        if (this.currentPlayer.equals(this.player1)) {
            return this.grid1;
        }
        return this.grid2;
    }

    /**
     * @return La grille de l'adversaire.
     */
    public Grid getOppositeGrid() {
        if (this.currentPlayer.equals(this.player1)) {
            return this.grid2;
        }
        return this.grid1;
    }

    /**
     * Place un navire sur la grille du joueur actuel.
     * 
     * @param ship Le navire à placer.
     */
    public void placeShip(Ship ship) {
        ShipIterator iterator = new ShipIterator(ship.getPos());
        while (iterator.hasNext()) {
            Point p = iterator.next();
            this.getCurrentGrid().getGrid()[p.x][p.y].setHasShip(true);
        }
        fireChangement();
    }

    /**
     * Effectue un tir sur la grille de l'adversaire.
     * 
     * @param x La coordonnée X de la cellule à toucher.
     * @param y La coordonnée Y de la cellule à toucher.
     * @param grid La grille de l'adversaire.
     * @return Le résultat du tir : 
     *         -1 si la cellule a déjà été touchée,
     *         0 si un navire a été touché mais pas coulé,
     *         1 si l'eau a été touchée,
     *         2 si un navire a été coulé.
     */
    public int fireShot(int x, int y, Grid grid) {
        Cell cell = grid.getGrid()[x][y];
        if (cell.getClicked()) {
            return -1;  // La case a déjà été cliquée
        }
        cell.setClicked(true);
        if (cell.getHasShip()) {
            fireChangement();  // Changement d'état
            for (Ship ship : getOppositePlayerShips()) {
                ship.registerHit(new Point(x, y));
            }
            if (isShipSunk(new Point(x, y), grid)) {
                return 2;  // Navire coulé
            }
            return 0;  // Tir sur un navire
        } 
        else {
            fireChangement();  // Changement d'état
            return 1;  // Tir dans l'eau
        }
    }

    /**
     * Vérifie si un navire a été coulé à partir du point donné.
     * 
     * @param p Le point sur lequel le tir a été effectué.
     * @param grid La grille de l'adversaire.
     * @return true si le navire est coulé, false sinon.
     */
    public boolean isShipSunk(Point p, Grid grid) {
        ShipListIterator iterator = new ShipListIterator(getOppositePlayerShips());
        while (iterator.hasNext()) {
            Ship ship = iterator.next();
            if (ship.getPos().contains(p)) {
                return ship.isSunk();
            }
        }
        return false;
    }

    /**
     * @return La liste des navires de l'adversaire.
     */
    private List<Ship> getOppositePlayerShips() {
        if (currentPlayer.equals(player1)) {
            return player2.getShips();
        }
        return player1.getShips();
    }

    /**
     * Vérifie si la partie est terminée.
     * 
     * @return true si la partie est terminée, false sinon.
     */
    public boolean isOver() {
        ShipListIterator iterator = new ShipListIterator(getOppositePlayerShips());
        while (iterator.hasNext()) {
            Ship ship = iterator.next();
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;  // La partie est terminée
    }

    /**
     * @return Le joueur gagnant si la partie est terminée, sinon null.
     */
    public Player getWinner() {
        if (isOver()) {
            return this.currentPlayer;
        }
        return null;
    }

    /**
     * Change le joueur courant.
     */
    public void changePlayer() {
        if (this.currentPlayer.equals(this.player1)) {
            this.currentPlayer = this.player2;
        } else {
            this.currentPlayer = this.player1;
        }
        fireChangement();
    }

    /**
     * Vérifie si les coordonnées du tir sont valides (dans les limites de la grille et non déjà touchées).
     * 
     * @param x La coordonnée X.
     * @param y La coordonnée Y.
     * @return true si le tir est valide, sinon false.
     */
    public boolean isHitValid(int x, int y) {
        if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
            return false;  // Coordonnées hors limites
        }
        Cell cell = getOppositeGrid().getGrid()[x][y];
        return !cell.getClicked();  // La case n'a pas été touchée
    }

    /**
     * Vérifie si le placement d'un navire est valide sur la grille du joueur actuel.
     * 
     * @param ship Le navire à placer.
     * @return 0 si le placement est valide, 1 sinon.
     */
    public int isPlacementValid(Ship ship) {
        List<Point> positions = ship.getPos();
        Grid grid = getCurrentGrid();
        if (ship.getDirection() == 0) {  // Direction horizontale
            if (positions.get(0).y + ship.getSize() > SIZE) {
                return 1;  // Placement hors limite
            }
        } else if (ship.getDirection() == 1) {  // Direction verticale
            if (positions.get(0).x + ship.getSize() > SIZE) {
                return 1;  // Placement hors limite
            }
        }
        ShipIterator iterator = new ShipIterator(positions);
        while (iterator.hasNext()) {
            Point p = iterator.next();
            if (p.x < 0 || p.x >= SIZE || p.y < 0 || p.y >= SIZE) {
                return 1;  // Position hors de la grille
            }
            if (grid.getGrid()[p.x][p.y].getHasShip()) {
                return 1;  // La case est déjà occupée par un navire
            }
        }
        return 0;  // Placement valide
    }
}

