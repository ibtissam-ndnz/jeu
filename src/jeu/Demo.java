package jeu;
import jeu.modele.*;
import jeu.modele.ships.*;

public class Demo{

	public static void main(String[] args) {
        	Grid grid = new Grid();
        	Ship ship = new Carrier(2,3,false);
        	grid.placeShip(ship);
        	System.out.println(grid.toString());
    }
}
