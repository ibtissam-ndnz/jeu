package jeu.modele.logics;
//ooo
import java.awt.Point;
import java.util.Iterator;
import java.util.List;

public class ShipIterator implements Iterator<Point> {
    
    public List<Point> positions;
    public int index;

    public ShipIterator(List<Point> positions) {
        this.positions = positions;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < positions.size();
    }

    @Override
    public Point next() {
        return positions.get(index++);
    }
}

