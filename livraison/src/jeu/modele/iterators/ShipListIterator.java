package jeu.modele.iterators;

import jeu.modele.ships.Ship;
import java.util.Iterator;
import java.util.List;

/**
 * Un itérateur qui permet de parcourir une liste de navires.
 */
public class ShipListIterator implements Iterator<Ship> {
    
    public List<Ship> ships;  // Liste des navires
    public int index;         // Index actuel dans la liste des navires

    /**
     * Constructeur de l'itérateur pour une liste de navires.
     * @param ships La liste des navires.
     * @throws IllegalArgumentException Si la liste des navires est nulle.
     */
    public ShipListIterator(List<Ship> ships) {
        this.ships = ships;
        this.index = 0;
    }

    /**
     * Méthode qui vérifie s'il reste des navires à itérer.
     * @return true si l'itérateur a encore des navires à parcourir, false sinon.
     */
    @Override
    public boolean hasNext() {
        return index < ships.size();  // Vérifie si l'index est encore dans les limites de la liste des navires
    }

    /**
     * Méthode qui retourne le prochain navire dans la liste.
     * @return Le prochain navire de type `Ship`.
     */
    @Override
    public Ship next() {
        if (!hasNext()) {
            return null;  //retourne null si aucun navire n'est disponible
        }
        return ships.get(index++);  // Récupère le navire et incrémente l'index
    }
}

