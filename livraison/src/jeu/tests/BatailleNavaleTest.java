package jeu.tests;

import jeu.modele.logics.BatailleNavale;
import jeu.modele.players.Human;
import jeu.modele.players.RandomPlayer;
import jeu.modele.ships.Destroyer;
import jeu.modele.ships.Ship;
import java.awt.Point;
import java.util.Scanner;
import java.util.List;

public class BatailleNavaleTest {
    public static void runTests() {
        System.out.println("Running tests - BatailleNavale");

        Human player1 = new Human("Player 1", new Scanner(System.in));
        RandomPlayer player2 = new RandomPlayer();
        BatailleNavale game = new BatailleNavale(player1, player2);

        assert game.getCurrentPlayer() == player1 : "Constructor failed!";
        System.out.println("Constructor passed");

        game.changePlayer();
        assert game.getCurrentPlayer() == player2 : "changePlayer() test failed!";
        game.changePlayer();
        assert game.getCurrentPlayer() == player1 : "changePlayer() test failed!";
        System.out.println("changePlayer() tests passed");

        Ship ship = new Destroyer(0, 0, 0);
        assert game.isPlacementValid(ship) == 0 : "isPlacementValid(ship) test failed!";
        game.placeShip(ship);
        assert game.getCurrentGrid().getGrid()[0][0].getHasShip() : "placeShip(...) test failed at (0,0)!";
        assert game.getCurrentGrid().getGrid()[0][1].getHasShip() : "placeShip(...) test failed at (0,1)!";
        System.out.println("placeShip(...) tests passed");

        assert game.fireShot(0, 0, game.getCurrentGrid()) == 0 : "fireShot(...) hit test failed!";
        assert game.fireShot(5, 5, game.getCurrentGrid()) == 1 : "fireShot(...) miss test failed!";
        assert game.fireShot(0, 0, game.getCurrentGrid()) == -1 : "fireShot(...) repeat test failed!";
        System.out.println("fireShot(...) tests passed");

        assert game.isHitValid(1, 1) : "isHitValid(...) on unclicked cell should be true!";
        game.fireShot(1, 1, game.getOppositeGrid());
        assert !game.isHitValid(1, 1) : "isHitValid(...) on clicked cell should be false!";
        assert !game.isHitValid(-1, 5) : "isHitValid(...) with negative coordinates should be false!";
        assert !game.isHitValid(10, 0) : "isHitValid(...) with out-of-bounds x should be false!";
        assert !game.isHitValid(0, 10) : "isHitValid(...) with out-of-bounds y should be false!";
        System.out.println("isHitValid(...) tests passed");

        
        Ship dummy = new Destroyer(1, 1, 0);
        dummy.setPosition(1, 1);
        player2.getShips().add(dummy);
        game.changePlayer();
        game.placeShip(dummy);

        game.fireShot(1, 1, game.getOppositeGrid());
        game.fireShot(2, 1, game.getOppositeGrid());

        assert dummy.isSunk() : "Ship should be sunk!";
        assert game.isOver() : "Game should be over when all opponent ships are sunk!";
        System.out.println("isOver(...) and isSunk(...) logic tests passed");

        System.out.println("All tests passed in BatailleNavaleTest");
    }
}
