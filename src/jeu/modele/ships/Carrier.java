package jeu.modele.ships;


public class Carrier extends Ship{
	public Carrier(int x, int y, int direction){
		super(5, direction, "Carrier");
		setPosition(x,y);
	}
	
}
