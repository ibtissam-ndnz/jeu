package jeu.modele.ships;

/**
 * Classe représentant un navire de type "Submarine" (Sous-marin).
 * Un Submarine est un navire de taille 3 qui hérite de la classe abstraite Ship.
 * Il est initialisé avec une position, une direction et un nom spécifique.
 */
public class Submarine extends Ship {

    /**
     * Constructeur de la classe Submarine.
     * Ce constructeur initialise un Submarine avec une taille de 3 cases, 
     * une direction donnée et un nom spécifique "Submarine".
     * Il définit également la position initiale du navire en appelant la méthode setPosition.
     * 
     * @param x La coordonnée x de la position de départ du navire
     * @param y La coordonnée y de la position de départ du navire
     * @param direction La direction du navire (0 pour vertical, 1 pour horizontal)
     */
    public Submarine(int x, int y, int direction){
        super(3, direction, "Submarine");
        setPosition(x, y);
    }
}

