package jeu.tests;

import java.awt.Point;
import java.util.List;
import java.util.ArrayList;
import jeu.modele.logics.BatailleNavale;
import jeu.modele.players.Player;
import jeu.modele.ships.Ship;
import jeu.modele.ships.Destroyer;
import jeu.modele.logics.Grid;
import jeu.modele.logics.Cell;

public class GridTest {
    public static void runTests() {
        System.out.println("Running tests - Grid and Cell");
        
        
        Grid grid = new Grid();
        assert grid.getGrid() != null : "Constructor failed! - Grid";
        
        grid.getGrid()[0][0] = new Cell(false, false);
        assert grid.getGrid()[0][0].getClicked() == false : "getClicked() failed";  
         
        grid.getGrid()[0][0].setClicked(true);
        assert grid.getGrid()[0][0].getClicked() : "setClicked() failed";    
        
        grid.getGrid()[0][0].setHasShip(true);
        assert grid.getGrid()[0][0].getHasShip() : "hasShip() failed";            
        
        
        
        System.out.println("All tests passed.");
    }
}

