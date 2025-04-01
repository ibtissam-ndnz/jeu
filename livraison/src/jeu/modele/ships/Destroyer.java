package jeu.modele.ships;

/**
 * Classe représentant un navire de type "Destroyer" (Destroyer).
 * Un Destroyer est un navire de taille 3 qui hérite de la classe abstraite Ship.
 * Il est initialisé avec une position, une direction et un nom spécifique.
 */
public class Destroyer extends Ship {

    /**
     * Constructeur de la classe Destroyer.
     * Ce constructeur initialise un Destroyer avec une taille de 3 cases, 
     * une direction donnée et un nom spécifique "Destroyer".
     * Il définit également la position initiale du navire en appelant la méthode setPosition.
     * 
     * @param x La coordonnée x de la position de départ du navire
     * @param y La coordonnée y de la position de départ du navire
     * @param direction La direction du navire (0 pour vertical, 1 pour horizontal)
     */
    public Destroyer(int x, int y, int direction){
        super(3, direction, "Destroyer");
        setPosition(x, y);
    }
}

