package jeu;

import jeu.modele.Grid;
import jeu.modele.ships.Carrier;
import java.util.Scanner;
import jeu.modele.players.*;
import jeu.modele.BatailleNavale;

public class Demo {
    public static void main(String[] args) {
        Grid grid = new Grid();
        Player human = new Human("player1", new Scanner(System.in));
        Player human2 = new Human("player2", new Scanner(System.in));
        BatailleNavale game = new BatailleNavale(human, human2);
        
        Carrier carrier = new Carrier(2, 3, false);
        
        /*String validation = grid.validateShipPlacement(carrier);
        System.out.println("Validation result for Carrier at (2,3): " + validation);*/
        
        
       /* if (validation.equals("valid")) {
            grid.placeShip(carrier);
            System.out.println("Carrier placed on grid.");
        } else {
            System.out.println("Carrier placement invalid.");
        }
        
        System.out.println("Initial grid:");
        System.out.println(grid.toString());
        
        String result = grid.fireShot(10, 10);
        System.out.println("Firing at (2,3): " + result);
        String result1 = grid.fireShot(2, 3);
        System.out.println("Firing at (2,3):" + result1);
        System.out.println(grid.toString());*/
        
        human.chooseMove(game);
        
        
    }
}

