package jeu.modele.ships;


public class Destroyer extends Ship{
	public Destroyer(int x, int y, int direction){
		super(3, direction, "Destroyer");
		setPosition(x,y);
	}
}
