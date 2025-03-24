package jeu.modele.players;

import jeu.modele.ships.*;
import java.awt.Point;
import java.util.List;
import java.util.ArrayList;
import jeu.modele.logics.BatailleNavale;

/**
 * Classe abstraite représentant un joueur dans le jeu de Bataille Navale.
 * Cette classe contient les comportements communs pour tous les types de joueurs.
 */
public abstract class AbstractPlayer implements Player {

    protected List<Ship> ships;  // Liste des navires du joueur
    protected String name;       // Nom du joueur

    /**
     * Constructeur d'un joueur avec un nom.
     * @param name Le nom du joueur.
     */
    public AbstractPlayer(String name) {
        this.name = name;
        this.ships = new ArrayList<>(); 
    }

    /**
     * Méthode qui retourne la liste des navires du joueur.
     * @return La liste des navires.
     */
    @Override
    public List<Ship> getShips() {
        return ships;
    }

    /**
     * Méthode qui définit la liste des navires du joueur.
     * @param ships La nouvelle liste des navires.
     */
    @Override
    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }

    /**
     * Méthode qui retourne le nom du joueur sous forme de chaîne.
     * @return Le nom du joueur.
     */
    @Override
    public String toString() {
        return this.name;
    }

    /**
     * Méthode abstraite pour l'attaque.
     * @param game Le jeu BatailleNavale.
     */
    @Override
    public abstract void attack(BatailleNavale game);

    /**
     * Méthode abstraite pour choisir un coup.
     * @return Le point choisi pour le tir.
     */
    @Override
    public abstract Point chooseMove();

    /**
     * Méthode abstraite pour placer les navires du joueur.
     * @param game Le jeu BatailleNavale.
     */
    @Override
    public abstract void placeShips(BatailleNavale game);

    /**
     * Méthode qui initialise les navires du joueur.
     */
    protected void initialiseShips() {
        ships.add(new Carrier(0, 0, 0));
        ships.add(new Battleship(0, 1, 0));
        ships.add(new Destroyer(0, 2, 0));
        ships.add(new Submarine(0, 3, 0));
        ships.add(new PatrolBoat(0, 4, 0));
    }

    /**
     * Méthode qui gère le résultat d'une attaque sur l'opposant.
     * @param status Le statut de l'attaque : 0 pour touché, 1 pour raté, 2 pour coulé.
     * @param game Le jeu BatailleNavale.
     * @param p La position de l'attaque.
     */
    protected void handleAttackResult(int status, BatailleNavale game, Point p) {
        if (status == 0) {
            System.out.println("Touché!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
            if (!game.isOver()) {
                attack(game);
            }
        } else if (status == 1) {
            System.out.println("Raté!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
        } else if (status == 2) {
            System.out.println("Coulé!");
            game.getOppositeGrid().getGrid()[p.x][p.y].setClicked(true);
            if (!game.isOver()) {
                attack(game);
            }
        } else {
            System.out.println("Déjà choisi!");
            attack(game); 
        }
    }
}

