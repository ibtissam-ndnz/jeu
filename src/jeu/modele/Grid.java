package jeu.modele;
import jeu.modele.ships.Ship;
import java.util.ArrayList;
import java.util.List;
import java.awt.Point;

public class Grid{
	
	public static final int SIZE = 10;
	public Cell[][] grid;
	public Ship[] ship;

	public Grid(){
		this.ship = new Ship[5];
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

}
