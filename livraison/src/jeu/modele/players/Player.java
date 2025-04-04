package jeu.modele.players;

import jeu.modele.logics.*;
import jeu.modele.ships.*;
import java.util.Scanner;
import java.awt.Point;
import java.util.List;

/**
 * Interface représentant un joueur dans le jeu de bataille navale.
 * Définit les actions qu'un joueur peut effectuer, telles que l'attaque,
 * le placement des navires et le choix d'un mouvement.
 */
public interface Player{
    void attack(BatailleNavale game);
    void placeShips(BatailleNavale game);
    List<Ship> getShips();
    void setShips(List<Ship> ships);
    Point chooseMove();
}
