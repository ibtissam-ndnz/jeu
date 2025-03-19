package jeu.modele.logics;

import jeu.modele.ships.Ship;
import java.util.ArrayList;
import java.util.List;
import java.awt.Point;
import jeu.modele.ships.*;


public class Grid{
	
	public static final int SIZE = 10;
	public Cell[][] grid;

	public Grid(){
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
	
///////////////////////////
	public MyIterator iterator(){
		return new MyIterator(this.grid);
	}
//////////////////////////

	public String shotGridToString() {
		String s = "    A  B  C  D  E  F  G  H  I  J \n";
		
		for(int i=0;i<SIZE;i++){
			if( i == 9)
				s += ((i+1) + " ");
			else 
				s += ((i+1) + "  ");
			for(int j=0;j<SIZE;j++){
				if (grid[i][j].getClicked()) {
                    if (grid[i][j].getHasShip()) {
                        s += " X "; 
                    } else {
                        s += " O ";  
                    }
                } else {
                    s += " . ";  
                }
            }
			s += "\n";
		}
		return s;
    }

	
	@Override
	public String toString(){
		String s = "    A  B  C  D  E  F  G  H  I  J \n";
		
		for(int i=0;i<SIZE;i++){
			if( i == 9)
				s += ((i+1) + " ");
			else 
				s += ((i+1) + "  ");
			for(int j=0;j<SIZE;j++){
				if(this.grid[i][j].getClicked() && this.grid[i][j].getHasShip()){
					s += " X ";
				}
				else if(this.grid[i][j].getClicked() && !this.grid[i][j].getHasShip()){
					s += " ! ";
				}
				else if(this.grid[i][j].getHasShip()){
					s += " S ";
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
