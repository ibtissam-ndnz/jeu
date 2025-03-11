package jeu.modele;
import jeu.modele.ships.Ship;
import java.util.ArrayList;
import java.util.List;
import java.awt.Point;
import jeu.modele.ships.*;
import jeu.modele.players.*;


public class BatailleNavale {
	public static final int SIZE = 10;
	public Player player1;
	
	public Player player2;

    	public Grid grid;

    	public Player currentPlayer;
	

	public BatailleNavale(Player player1, Player player2) {
		this.player1 = player1;
		this.player2 = player2;
        	this.grid = new Grid();

        	this.currentPlayer = player1;
	}
	
	
	public Player getCurrentPlayer() {
		return this.currentPlayer;
  	}

  
  	/*public void execute(int row, int col) {
  		if(this.currentPlayer == this.player1){
  			
  		}
  	}
  	*/
	
  	

    public void placeShip(Ship ship){
		List<Point> pos = ship.getPos();
		for (Point i : pos) {
			this.grid.getGrid()[i.x][i.y].setHasShip(true);
        	}
	}
    

    /*public String getWinner() {

    }*/
    

    /*public boolean isOver() {
        
    }*/
    

        
    public String validateShipPlacement(Ship ship) {
	        for(Point p : ship.getPos()){
	            if(p.x < 0 || p.x >= SIZE || p.y < 0 || p.y >= SIZE){
                	return "Invalid coordinates (" + p.x + "," + p.y + ")";
            	    }
            	    if(this.grid.getGrid()[p.x][p.y].getHasShip()){
                	return "You already have a boat at (" + p.x + "," + p.y + ")";
            	    }
        	}
        	return "valid";
    	}


    public String fireShot(int x, int y) {
        	if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
                    return "Invalid coordinates";
        	}
        	Cell cell = this.grid.getGrid()[x][y];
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
    	
    public boolean isValid(int x, int y){
    		if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
                    return false;
        	} 
        	return true;
    }
}
