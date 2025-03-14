package jeu.modele.ships;


import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public class Battleship extends Ship{
	public Battleship(int x, int y, int direction){
		super(4, direction);
		setPosition(x,y);
	}
	
	@Override
	public String toString(){
		return "Battleship --> taille 4";
	}
	
}
