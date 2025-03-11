package jeu.modele;
import jeu.modele.ships.Ship;
import java.util.ArrayList;
import java.util.List;
import java.awt.Point;
import jeu.modele.ships.*;



public class Grid{
	
	public static final int SIZE = 10;
	public Cell[][] grid;
	public Ship[] ship;

	public Grid(){
		this.ship = new Ship[10];
		this.grid = new Cell[SIZE][SIZE];
		for(int i=0;i<SIZE;i++){
			for(int j=0;j<SIZE;j++){
				this.grid[i][j] = new Cell(false,false);
			}
		}
	}
	
	@Override
	public String toString(){
		String s = "";
		for(int i=0;i<SIZE;i++){
			for(int j=0;j<SIZE;j++){
				if(this.grid[i][j].isClicked()){
					s += " X ";
				}
				else if(this.grid[i][j].getHasShip()){
					s += " = ";
				}
				else{
					s += " . ";
				}
			}
			s += "\n";
		}
		return s;
	}
	
	public void placeShip(Ship ship){
		List<Point> pos = ship.getPos();
		for (Point i : pos) {
			this.grid[i.x][i.y].setHasShip(true);
        	}
	}


    	public String validateShipPlacement(Ship ship) {
	        for(Point p : ship.getPos()){
	            if(p.x < 0 || p.x >= SIZE || p.y < 0 || p.y >= SIZE){
                	return "Invalid coordinates (" + p.x + "," + p.y + ")";
            	    }
            	    if(grid[p.x][p.y].getHasShip()){
                	return "You already have a boat at (" + p.x + "," + p.y + ")";
            	    }
        	}
        	return "valid";
    	}


    	public String fireShot(int x, int y) {
        	if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
                    return "Invalid coordinates";
        	}
        	Cell cell = grid[x][y];
        	if (cell.isClicked()) {
        	    return "Already clicked";
        	}
        	cell.setClicked(true);
        	if (cell.getHasShip()) {
        	    return "Hit";
        	} else {
            	    return "Miss";
        	}
    	}




}
