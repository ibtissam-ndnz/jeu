package jeu.modele.logics;

import jeu.modele.ships.Ship;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ShipListIterator implements Iterator<Ship> {
    
    public List<Ship> ships;
    public int index;

    public ShipListIterator(List<Ship> ships) {
        if (ships == null) {
            throw new IllegalArgumentException("list des ships pas de null");
        }
        this.ships = ships;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < ships.size();
    }

    @Override
    public Ship next() {
        if (!hasNext()) {
            throw new NoSuchElementException("il n y a pas des ships en ce moment pour iterater");
        }
        return ships.get(index++);
    }
}

