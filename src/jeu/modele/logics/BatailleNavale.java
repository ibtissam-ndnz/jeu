package jeu.modele.logics;

import jeu.util.AbstractModeleEcoutable;
import jeu.modele.ships.Ship;
import java.util.ArrayList;
import java.util.List;
import java.awt.Point;
import jeu.modele.ships.*;
import jeu.modele.players.*;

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

    public Player getCurrentPlayer() {
        return this.currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
        fireChangement(); 
    }
    
    public Grid getCurrentGrid(){
    	if (this.currentPlayer.equals(this.player1)){
    		return this.grid1;
    	}
    	return this.grid2;
    }
    
    public Grid getOppositeGrid(){
    	if (this.currentPlayer.equals(this.player1)){
    		return this.grid2;
    	}
    	return this.grid1;
    }

    public void placeShip(Ship ship) {
        List<Point> pos = ship.getPos();
        for (Point i : pos) {
            this.getCurrentGrid().getGrid()[i.x][i.y].setHasShip(true);
        }
        fireChangement(); 
    }

    public int isPlacementValid(Ship ship) {
        for (Point p : ship.getPos()) {
            if (p.x < 0 || p.x >= SIZE || p.y < 0 || p.y >= SIZE) {
                return 1; 
            } else if (this.getCurrentGrid().getGrid()[p.x][p.y].getHasShip()) {
                return 2; 
            }
        }
        return 0; 
    }

    public boolean isHitValid(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }
    
    public void changePlayer(){
    	if(this.currentPlayer.equals(this.player1)){
			this.currentPlayer = this.player2;		
		}
		else{
			this.currentPlayer = this.player1;
		}
		fireChangement(); 
    }
    
    public int fireShot(int x, int y, Grid grid){
        Cell cell = grid.getGrid()[x][y];
        if (cell.getClicked()) {
            return 2;
        }
        cell.setClicked(true);
        if (cell.getHasShip()) {
            fireChangement();
            return 0;
        } else {
            fireChangement(); 
            return 1;
        }
    }
    
    public boolean isOver(){
	MyIterator iter = this.getOppositeGrid().iterator();
	while (iter.hasNext()){
		Cell cell = iter.next();
		if (cell.getHasShip() && !cell.getClicked()){
			return false;
		}
	}

    	/*for(int i=0;i<10;i++){
    		for(int j=0;j<10;j++){
    			if(this.getOppositeGrid().getGrid()[i][j].getHasShip()){
    				if(!this.getOppositeGrid().getGrid()[i][j].getClicked())
    					return false;
    			}
    		}
    	}*/
    	return true;
    }
    
    public Player getWinner(){
    	return getCurrentPlayer();
    }
}

