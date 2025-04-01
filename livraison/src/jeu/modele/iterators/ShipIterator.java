package jeu.modele.iterators;

import java.awt.Point;
import java.util.Iterator;
import java.util.List;

/**
 * Un itérateur qui permet de parcourir les positions d'un navire sur la grille.
 * Chaque position est représentée par un objet de type `Point`.
 */
public class ShipIterator implements Iterator<Point> {
    
    public List<Point> positions;  // Liste des positions du navire (chaque position est un Point)
    public int index;              // Index actuel dans la liste des positions

    /**
     * Constructeur de l'itérateur pour un navire donné.
     * @param positions La liste des positions du navire.
     */
    public ShipIterator(List<Point> positions) {
        this.positions = positions;
        this.index = 0;
    }

    /**
     * Méthode qui vérifie s'il reste des positions à itérer.
     * @return true si l'itérateur a encore des positions à parcourir, false sinon.
     */
    @Override
    public boolean hasNext() {
        return index < positions.size();  // Vérifie si l'index est encore dans les limites de la liste
    }

    /**
     * Méthode qui retourne la prochaine position du navire.
     * @return La position suivante sous forme d'un objet `Point`.
     * @throws IndexOutOfBoundsException Si l'index dépasse la taille de la liste des positions.
     */
    @Override
    public Point next() {
        return positions.get(index++);  // Récupère la position et incrémente l'index
    }
}

