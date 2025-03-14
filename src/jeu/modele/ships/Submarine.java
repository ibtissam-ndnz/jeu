package jeu.modele.ships;


import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public class Submarine extends Ship{
	public Submarine(int x, int y, int direction){
		super(3, direction);
		setPosition(x,y);
	}
	
	@Override
	public String toString(){
		return "Submarine --> taille 3";
	}
	
}
