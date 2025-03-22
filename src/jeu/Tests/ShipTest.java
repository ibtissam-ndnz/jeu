package jeu.Tests;

import jeu.modele.ships.Ship;
import java.awt.Point;
import java.util.List;
import java.util.ArrayList;

public class ShipTest {
    public static void runTests() {
        System.out.println("Running tests - Ship");
        Ship ship = new Ship(3, 0, "test") {
        };
        ship.setPosition(2, 2);
        List<Point> positions = ship.getPos();
        assert positions.size() == 3 : "Ship size test failed!";
        assert positions.contains(new Point(2, 2)) : "Ship position test failed!";
        assert positions.contains(new Point(2, 3)) : "Ship position test failed!";
        assert positions.contains(new Point(2, 4)) : "Ship position test failed!";
        System.out.println("All Ship tests passed successfully!");
    }
}
