package jeu.modele.iterators;

import jeu.modele.ships.Ship;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ShipListIterator implements Iterator<Ship> {
    
    public List<Ship> ships;
    public int index;

    public ShipListIterator(List<Ship> ships) {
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
            return null;
        }
        return ships.get(index++);
    }
}

