package jeu.modele.ships;


import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public class PatrolBoat extends Ship{
	public PatrolBoat(int x, int y, int direction){
		super(2, direction);
		setPosition(x,y);
	}
	
	@Override
	public String toString(){
		return "PatrolBoat --> taille 2";
	}
	
}
