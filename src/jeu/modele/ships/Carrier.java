package jeu.modele.ships;


import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public class Carrier extends Ship{
	public Carrier(int x, int y, int direction){
		super(5, direction);
		setPosition(x,y);
	}
	
	@Override
	public String toString(){
		return "Carrier --> taille 5";
	}
	
}
