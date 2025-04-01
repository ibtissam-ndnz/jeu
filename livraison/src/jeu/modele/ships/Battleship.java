package jeu.modele.ships;

/**
 * Classe représentant un navire de type "Battleship" (Cuirassé).
 * Un Battleship est un navire de taille 4 qui hérite de la classe abstraite Ship.
 * Il est initialisé avec une position, une direction et un nom spécifique.
 */
public class Battleship extends Ship {

    /**
     * Constructeur de la classe Battleship.
     * Ce constructeur initialise un Battleship avec une taille de 4 cases, 
     * une direction donnée et un nom spécifique "BattleShip".
     * Il définit également la position initiale du navire en appelant la méthode setPosition.
     * 
     * @param x La coordonnée x de la position de départ du navire
     * @param y La coordonnée y de la position de départ du navire
     * @param direction La direction du navire (0 pour vertical, 1 pour horizontal)
     */
    public Battleship(int x, int y, int direction){
        super(4, direction, "BattleShip");
        setPosition(x, y);
    }
}
