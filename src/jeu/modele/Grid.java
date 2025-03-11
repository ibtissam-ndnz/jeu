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
		this.ship = new Ship[5];
		this.grid = new Cell[SIZE][SIZE];
		for(int i=0;i<SIZE;i++){
			for(int j=0;j<SIZE;j++){
				this.grid[i][j] = new Cell(false,false);
			}
		}
	}
	
	public Cell[][] getGrid(){
		return this.grid;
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
	
}
