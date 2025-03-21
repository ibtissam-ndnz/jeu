package jeu.modele.ships;

public class Submarine extends Ship{
	public Submarine(int x, int y, int direction){
		super(3, direction, "Submarine");
		setPosition(x,y);
	}

}
