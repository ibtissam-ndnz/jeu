package jeu.Tests;

import jeu.modele.logics.ShipIterator;
import jeu.modele.logics.ShipListIterator;
import jeu.modele.ships.Ship;
import jeu.modele.ships.Destroyer;
import java.awt.Point;
import java.util.List;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class IteratorTest {
    public static void runTests() {
        System.out.println("Running tests - Iterators");

        List<Point> points = new ArrayList<>();
        points.add(new Point(1, 1));
        points.add(new Point(1, 2));

        ShipIterator si = new ShipIterator(points);
        int count = 0;
        while (si.hasNext()) {
            Point p = si.next();
            assert points.contains(p) : "ShipIterator returned the false point";
            count++;
        }
        List<Ship> ships = new ArrayList<>();
        ships.add(new Destroyer(0, 0, 0));
        ships.add(new Destroyer(0, 1, 0));

        ShipListIterator sli = new ShipListIterator(ships);
        count = 0;
        while (sli.hasNext()) {
            Ship s = sli.next();
            count++;
        }
        assert count == ships.size() : "ShipListIterator wrong size!";

        System.out.println("ShipListIterator test passed");
        System.out.println("All Iterator tests passed");
    }
}
