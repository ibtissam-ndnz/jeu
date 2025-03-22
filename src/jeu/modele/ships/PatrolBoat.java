package jeu.modele.ships;

/**
 * Classe représentant un navire de type "PatrolBoat" (Bateau de patrouille).
 * Un PatrolBoat est un navire de taille 2 qui hérite de la classe abstraite Ship.
 * Il est initialisé avec une position, une direction et un nom spécifique.
 */
public class PatrolBoat extends Ship {

    /**
     * Constructeur de la classe PatrolBoat.
     * Ce constructeur initialise un PatrolBoat avec une taille de 2 cases, 
     * une direction donnée et un nom spécifique "PatrolBoat".
     * Il définit également la position initiale du navire en appelant la méthode setPosition.
     * 
     * @param x La coordonnée x de la position de départ du navire
     * @param y La coordonnée y de la position de départ du navire
     * @param direction La direction du navire (0 pour vertical, 1 pour horizontal)
     */
    public PatrolBoat(int x, int y, int direction){
        super(2, direction, "PatrolBoat");
        setPosition(x, y);
    }
}

