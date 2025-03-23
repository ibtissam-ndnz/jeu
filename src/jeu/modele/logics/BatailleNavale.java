package jeu.modele.logics;

import jeu.modele.iterators.*;
import jeu.modele.ships.*;
import jeu.modele.players.*;
import java.util.List;
import java.awt.Point;
import jeu.util.*;

public class BatailleNavale extends AbstractModeleEcoutable {

    public static final int SIZE = 10;
    public Player player1;
    public Player player2;
    public Grid grid1;
    public Grid grid2;
    public Player currentPlayer;

    public BatailleNavale(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.grid1 = new Grid();
        this.grid2 = new Grid();
        this.currentPlayer = player1;
    }

	public Player getPlayer1(){
		return this.player1;
	}
	
	public void setPlayer1(Player player1){
		this.player1 = player1;
		fireChangement();
	}

	public Player getPlayer2(){
		return this.player2;
	}
	
	public void setPlayer2(Player player2){
		this.player2 = player2;
		fireChangement();
	}
	
	public Grid getGrid1(){
		return this.grid1;
	}
	
	public void setGrid1(Grid grid1){
		this.grid1 = grid1;
		fireChangement();
	}
	
	public Grid getGrid2(){
		return this.grid2;
	}
	
	public void setGrid2(Grid grid2){
		this.grid2 = grid2;
		fireChangement();
	}
	
    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
        fireChangement();
    }

    public Grid getCurrentGrid() {
    	if (this.currentPlayer.equals(this.player1)){
    		return this.grid1;
    	}
        return this.grid2;
    }

    public Grid getOppositeGrid() {
        if (this.currentPlayer.equals(this.player1)){
    		return this.grid2;
    	}
        return this.grid1;
    }

	public void placeShip(Ship ship) {
		ShipIterator iterator = new ShipIterator(ship.getPos());
		while (iterator.hasNext()) {
		    Point p = iterator.next();
		    this.getCurrentGrid().getGrid()[p.x][p.y].setHasShip(true);
		}
		fireChangement();
	}


   public int fireShot(int x, int y, Grid grid) {
		Cell cell = grid.getGrid()[x][y];
		if (cell.getClicked()) {
		    return -1;  
		}
		cell.setClicked(true);
		if (cell.getHasShip()) {
		    fireChangement(); 
		    for (Ship ship : getOppositePlayerShips()) {
		        ship.registerHit(new Point(x, y));
		    }
		    if (isShipSunk(new Point(x, y), grid)) {
		        return 2;  
		    }
		    return 0; 
		} 
		else {
		    fireChangement();  
		    return 1;  
		}
	}
	
	public boolean isShipSunk(Point p, Grid grid) {
		ShipListIterator iterator = new ShipListIterator(getOppositePlayerShips());
		while (iterator.hasNext()) {
		    Ship ship = iterator.next();
		    if (ship.getPos().contains(p)) {
		        return ship.isSunk();
		    }
		}
		return false;
	}

    private List<Ship> getOppositePlayerShips() {
    	if (currentPlayer.equals(player1)){
    		return player2.getShips();
    	}
        return player1.getShips();
    }

	public boolean isOver() {
		ShipListIterator iterator = new ShipListIterator(getOppositePlayerShips());
		while (iterator.hasNext()) {
		    Ship ship = iterator.next();
		    if (!ship.isSunk()) {
		        return false;
		    }
		}
		return true;
	}

    public Player getWinner() {
        if (isOver()) {
            return this.currentPlayer;
        }
        return null;
    }

    public void changePlayer() {
    	if(this.currentPlayer.equals(this.player1)){
    		this.currentPlayer = this.player2;
    	}
    	else {
    		this.currentPlayer = this.player1;
    	}
        fireChangement();
    }

    public boolean isHitValid(int x, int y) {
        if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
            return false; 
        }
        Cell cell = getOppositeGrid().getGrid()[x][y];
        return !cell.getClicked();
    }

	public int isPlacementValid(Ship ship) {
		List<Point> positions = ship.getPos();
		Grid grid = getCurrentGrid();
		if (ship.getDirection() == 0) { 
		    if (positions.get(0).y + ship.getSize() > SIZE) {
		        return 1; 
		    }
		} else if (ship.getDirection() == 1) { 
		    if (positions.get(0).x + ship.getSize() > SIZE) {
		        return 1;
		    }
		}
		ShipIterator iterator = new ShipIterator(positions);
		while (iterator.hasNext()) {
        	Point p = iterator.next();
		    if (p.x < 0 || p.x >= SIZE || p.y < 0 || p.y >= SIZE) {
		        return 1;  
		    }
		    if (grid.getGrid()[p.x][p.y].getHasShip()) {
		        return 1;  
		    }
		}
		return 0;
	}
}

