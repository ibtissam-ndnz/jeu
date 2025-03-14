package jeu.modele.ships;


import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public class Destroyer extends Ship{
	public Destroyer(int x, int y, int direction){
		super(3, direction);
		setPosition(x,y);
	}
	
	@Override
	public String toString(){
		return "Destroyer --> taille 3";
	}
}
