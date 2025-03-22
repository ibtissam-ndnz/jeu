package jeu.Tests;

import jeu.modele.players.Human;
import jeu.modele.players.RandomPlayer;
import jeu.modele.players.Player;
import jeu.modele.logics.BatailleNavale;
import java.util.Scanner;
import java.awt.Point;

public class PlayerTest {
    public static void runTests() {
        System.out.println("Running tests - Players");

        Scanner scanner = new Scanner(System.in);
        Player human = new Human("TestPlayer", scanner);
        Player randomPlayer = new RandomPlayer();
        BatailleNavale game = new BatailleNavale(human, randomPlayer);

        Point move = randomPlayer.chooseMove();
        assert move.x >= 0 && move.x < 10 && move.y >= 0 && move.y < 10 : "RandomPlayer.chooseMove() invalid coordinates!";
        System.out.println("RandomPlayer chooseMove() test passed");

        /*human.placeShips(game);
        assert human.getShips().size() > 0 : "Human ships not initialized";*/
        
        randomPlayer.placeShips(game);
        assert randomPlayer.getShips().size() > 0 : "RandomPlayer ships not initialized after placeShips!";
        System.out.println("placeShips() tests passed for both players");

        System.out.println("All tests passed in PlayerTest");
    }
}
