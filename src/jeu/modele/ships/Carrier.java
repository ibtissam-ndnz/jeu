package jeu.modele.ships;

/**
 * Classe représentant un navire de type "Carrier" (Porte-avions).
 * Un Carrier est un navire de taille 5 qui hérite de la classe abstraite Ship.
 * Il est initialisé avec une position, une direction et un nom spécifique.
 */
public class Carrier extends Ship {

    /**
     * Constructeur de la classe Carrier.
     * Ce constructeur initialise un Carrier avec une taille de 5 cases, 
     * une direction donnée et un nom spécifique "Carrier".
     * Il définit également la position initiale du navire en appelant la méthode setPosition.
     * 
     * @param x La coordonnée x de la position de départ du navire
     * @param y La coordonnée y de la position de départ du navire
     * @param direction La direction du navire (0 pour vertical, 1 pour horizontal)
     */
    public Carrier(int x, int y, int direction){
        super(5, direction, "Carrier");
        setPosition(x, y);
    }
}

